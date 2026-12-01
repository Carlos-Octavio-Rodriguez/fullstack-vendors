package com.demo.order.application.port.input;

import com.demo.order.domain.model.PurchaseOrder;

import java.math.BigDecimal;
import java.util.UUID;


public interface CreatePurchaseOrderUseCase {
    PurchaseOrderResult create(CreatePurchaseOrderCommand command);

    record CreatePurchaseOrderCommand(
            String orderNumber,
            String description,
            BigDecimal amount,
            UUID ownerUserId
    ){}

    record PurchaseOrderResult(
            UUID id,
            String orderNumber,
            String description,
            BigDecimal amount,
            String status,
            UUID ownerUserId
    ){}
}
