package com.demo.order.application.port.output;

import com.demo.order.domain.model.PurchaseOrderStatus;
import org.hibernate.query.SortDirection;

import java.time.Instant;
import java.util.UUID;

public record PurchaseOrderSearchCriteria(
        UUID ownerUserId,
        PurchaseOrderStatus status,
        String orderNumber,
        Instant from,
        Instant to,
        int page,
        int size,
        String sortBy,
        SortDirection direction
) {
    public enum SortDirection{
        ASC,
        DESC
    }
}
