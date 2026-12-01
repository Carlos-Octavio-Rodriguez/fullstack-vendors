package com.demo.order.infrastructure.adapter.input.rest.dto;

import com.demo.order.application.port.output.PurchaseOrderSearchResult;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record PurchaseOrderSearchResponse(
        List<PurchaseOrderItem> items,
        int page,
        int size,
        long totalElements,
        int totalPages
) {
    public record PurchaseOrderItem(
            UUID id,
            String orderNumber,
            String description,
            BigDecimal amount,
            String status,
            UUID ownerUserId,
            Instant createdAt
    ) {
    }

    public static PurchaseOrderSearchResponse from(PurchaseOrderSearchResult result) {
        List<PurchaseOrderItem> items = result.items().stream()
                .map(item -> new PurchaseOrderItem(
                        item.id(),
                        item.orderNumber(),
                        item.description(),
                        item.amount(),
                        item.status().name(),
                        item.ownerUserId(),
                        item.createdAt()
                )).toList();

        return new PurchaseOrderSearchResponse(
                items,
                result.page(),
                result.size(),
                result.totalElements(),
                result.totalPages()
        );
    }
}