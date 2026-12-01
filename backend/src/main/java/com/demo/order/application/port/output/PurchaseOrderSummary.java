package com.demo.order.application.port.output;

import com.demo.order.domain.model.PurchaseOrderStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record PurchaseOrderSummary(
        UUID id,
        String orderNumber,
        String description,
        BigDecimal amount,
        PurchaseOrderStatus status,
        UUID ownerUserId,
        Instant createdAt
) {


}
