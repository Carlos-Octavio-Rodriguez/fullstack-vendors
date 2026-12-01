package com.demo.order.infrastructure.adapter.output.persistence.specification;

import com.demo.order.application.port.output.PurchaseOrderSearchCriteria;
import com.demo.order.infrastructure.adapter.output.persistence.entity.PurchaseOrderEntity;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Predicate;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseOrderSpecification {
    private PurchaseOrderSpecification() {
    }

    public static Specification<PurchaseOrderEntity> withFilters(
            PurchaseOrderSearchCriteria criteria
    ) {
        return (root, query, builder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (criteria.ownerUserId() != null) {
                predicates.add(
                        builder.equal(
                                root.get("ownerUserId"),
                                criteria.ownerUserId()
                        )
                );
            }

            if (criteria.status() != null) {
                predicates.add(
                        builder.equal(
                                root.get("status"),
                                criteria.status()
                        )
                );
            }

            if (criteria.orderNumber() != null &&
                    !criteria.orderNumber().isBlank()) {
                predicates.add(
                        builder.like(
                                builder.lower(root.get("orderNumber")),
                                "%" + criteria.orderNumber().trim().toLowerCase() + "%"
                        )
                );
            }

            if (criteria.from() != null) {
                predicates.add(
                        builder.greaterThanOrEqualTo(
                                root.get("createdAt"),
                                criteria.from()
                        )
                );
            }

            if(criteria.to() != null){
                predicates.add(
                        builder.lessThanOrEqualTo(
                                root.get("createdAt"),
                                criteria.to()
                        )
                );
            }

            return builder.and(predicates.toArray(new Predicate[0]));

        };
    }
}
