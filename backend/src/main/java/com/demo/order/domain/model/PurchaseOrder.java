package com.demo.order.domain.model;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record PurchaseOrder(
        UUID id,
        String orderNumber,
        String description,
        BigDecimal amount,
        PurchaseOrderStatus status,
        UUID ownerUserId,
        Instant createdAt,
        Instant updatedAt
) {
    public PurchaseOrder {
        if (id == null) {
            throw new IllegalArgumentException("Purchase order id is required");
        }

        if (orderNumber == null || orderNumber.isBlank()) {
            throw new IllegalArgumentException("Purchase order number is required");
        }

        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Purchase order description is required");
        }

        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Purchase order amount is required and cannot be less than zero");
        }

        if (status == null) {
            throw new IllegalArgumentException("Purchase order status is required");
        }

        if (ownerUserId == null) {
            throw new IllegalArgumentException("Purchase order owner user is required");
        }

        if (createdAt == null) {
            throw new IllegalArgumentException("Creation date is required");
        }

        if (updatedAt == null) {
            throw new IllegalArgumentException("Last update date is required");
        }

        if (updatedAt.isBefore(createdAt)) {
            throw new IllegalArgumentException("Last update cannot be before created at");
        }
    }

    public PurchaseOrder changeStatus(PurchaseOrderStatus newStatus) {
        boolean validTransition = switch(this.status){
            case PENDING ->
                newStatus ==  PurchaseOrderStatus.APPROVED
                        || newStatus == PurchaseOrderStatus.REJECTED
                        || newStatus == PurchaseOrderStatus.CANCELLED;

            case APPROVED ->
                newStatus ==  PurchaseOrderStatus.PENDING;

            case REJECTED, CANCELLED, PAID -> false;
        };

        if(!validTransition){
            throw new IllegalStateException(
                    "Cannot change order status from " + newStatus +
                            " to" + this.status
            );
        }

        return new PurchaseOrder(
                this.id,
                this.orderNumber,
                this.description,
                this.amount,
                newStatus,
                this.ownerUserId,
                this.createdAt,
                this.updatedAt
        );
    }
}
