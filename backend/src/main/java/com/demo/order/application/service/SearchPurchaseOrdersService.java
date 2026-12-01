package com.demo.order.application.service;

import com.demo.order.application.port.input.SearchPurchaseOrdersUseCase;
import com.demo.order.application.port.output.PurchaseOrdersRepositoryPort;
import com.demo.order.application.port.output.PurchaseOrderSearchCriteria;
import com.demo.order.application.port.output.PurchaseOrderSearchResult;

import java.util.Set;

public class SearchPurchaseOrdersService implements SearchPurchaseOrdersUseCase {

    private final PurchaseOrdersRepositoryPort purchaseOrdersRepository;

    public SearchPurchaseOrdersService(PurchaseOrdersRepositoryPort purchaseOrdersRepository){
        this.purchaseOrdersRepository = purchaseOrdersRepository;
    }

    @Override
    public PurchaseOrderSearchResult search(SearchPurchaseOrdersCommand command){
        PurchaseOrderServiceValidator.validate(command.criteria());

        Set<String> roles = command.roles();

        boolean isAdmin = roles.contains("ROLE_ADMIN");
        boolean isUser = roles.contains("ROLE_USER");

        if(!isAdmin && !isUser){
            throw new SecurityException("Permission denied");
        }

        var criteria = command.criteria();

        var authorizedCriteria = new PurchaseOrderSearchCriteria(
                isAdmin ? null : command.authenticatedUserId(),
                criteria.status(),
                criteria.orderNumber(),
                criteria.from(),
                criteria.to(),
                criteria.page(),
                criteria.size(),
                criteria.sortBy(),
                criteria.direction()
        );

        return purchaseOrdersRepository.search(authorizedCriteria);
    }
}
