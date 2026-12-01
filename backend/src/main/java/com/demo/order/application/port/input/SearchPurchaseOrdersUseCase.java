package com.demo.order.application.port.input;

import com.demo.order.application.port.output.PurchaseOrderSearchCriteria;
import com.demo.order.application.port.output.PurchaseOrderSearchResult;

import java.util.Set;
import java.util.UUID;

public interface SearchPurchaseOrdersUseCase {

    PurchaseOrderSearchResult search(SearchPurchaseOrdersCommand command);

    record SearchPurchaseOrdersCommand(
            UUID authenticatedUserId,
            Set<String> roles,
            PurchaseOrderSearchCriteria criteria
    ){}
}
