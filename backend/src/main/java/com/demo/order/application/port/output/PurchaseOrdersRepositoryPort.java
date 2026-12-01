package com.demo.order.application.port.output;

import com.demo.order.domain.model.PurchaseOrder;

import java.util.Optional;
import java.util.UUID;

public interface PurchaseOrdersRepositoryPort {
    PurchaseOrder save(PurchaseOrder purchaseOrder);

    Optional<PurchaseOrder> findById(UUID id);

    PurchaseOrderSearchResult search(
            PurchaseOrderSearchCriteria criteria
    );
}
