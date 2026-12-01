package com.demo.order.infrastructure.adapter.input.rest.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record PurchaseOrderResponse(
        UUID id,
        String orderNumber,
        String description,
        BigDecimal amount,
        String status,
        UUID ownerUserId
) {
}
