package com.demo.order.infrastructure.adapter.output.persistence.adapter;

import com.demo.order.application.port.output.PurchaseOrdersRepositoryPort;
import com.demo.order.application.port.output.PurchaseOrderSearchCriteria;
import com.demo.order.application.port.output.PurchaseOrderSearchResult;
import com.demo.order.application.port.output.PurchaseOrderSummary;
import com.demo.order.application.service.PurchaseOrderServiceValidator;
import com.demo.order.domain.model.PurchaseOrder;
import com.demo.order.infrastructure.adapter.output.persistence.entity.PurchaseOrderEntity;
import com.demo.order.infrastructure.adapter.output.persistence.mapper.PurchaseOrderPersistenceMapper;
import com.demo.order.infrastructure.adapter.output.persistence.repository.PurchaseOrderJpaRepository;
import com.demo.order.infrastructure.adapter.output.persistence.specification.PurchaseOrderSpecification;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Repository
public class PurchaseOrderPersistenceAdapter implements PurchaseOrdersRepositoryPort {

    private final PurchaseOrderJpaRepository jpaRepository;
    private final PurchaseOrderPersistenceMapper mapper;

    @PersistenceContext
    private EntityManager entityManager;

    public PurchaseOrderPersistenceAdapter(
            PurchaseOrderJpaRepository jpaRepository,
            PurchaseOrderPersistenceMapper mapper
    ) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public PurchaseOrder save(PurchaseOrder purchaseOrder) {
        var entity = mapper.toEntity(purchaseOrder);

        var saved = jpaRepository.save(entity);

        return mapper.toDomain(saved);
    }

    @Override
    public Optional<PurchaseOrder> findById(UUID id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public PurchaseOrderSearchResult search(PurchaseOrderSearchCriteria criteria) {
        PurchaseOrderServiceValidator.validate(criteria);

        var cb = entityManager.getCriteriaBuilder();

        // Consulta de resultados
        var query = cb.createQuery(PurchaseOrderSummary.class);
        var root = query.from(PurchaseOrderEntity.class);

        var predicates = PurchaseOrderSpecification
                .withFilters(criteria)
                .toPredicate(root, query, cb);

        query.select(
                cb.construct(
                        PurchaseOrderSummary.class,
                        root.get("id"),
                        root.get("orderNumber"),
                        root.get("description"),
                        root.get("amount"),
                        root.get("status"),
                        root.get("ownerUserId"),
                        root.get("createdAt")
                )
        );

        query.where(predicates);

        String sortField = criteria.sortBy();

        var sortExpression = root.get(sortField);

        if (criteria.direction() == PurchaseOrderSearchCriteria.SortDirection.ASC){
            query.orderBy(
                    cb.asc(sortExpression),
                    cb.asc(root.get("id"))
            );
        } else {
            query.orderBy(
                    cb.desc(sortExpression),
                    cb.desc(root.get("id"))
            );
        }

        var typedQuery = entityManager.createQuery(query);

        typedQuery.setFirstResult(criteria.page() * criteria.size());
        typedQuery.setMaxResults(criteria.size());

        var results = typedQuery.getResultList();

        // Consulta total de resultados
        var countQuery = cb.createQuery(Long.class);
        var countRoot = countQuery.from(PurchaseOrderEntity.class);

        var countPredicates = PurchaseOrderSpecification
                .withFilters(criteria)
                .toPredicate(countRoot, countQuery, cb);

        countQuery.select(cb.count(countRoot));
        countQuery.where(countPredicates);

        Long totalElements = entityManager
                .createQuery(countQuery)
                .getSingleResult();

        int totalPages = (int) Math.ceil(
                (double) totalElements / criteria.size()
        );

        return new PurchaseOrderSearchResult(
                results,
                criteria.page(),
                criteria.size(),
                totalElements,
                totalPages
        );

    }
}
