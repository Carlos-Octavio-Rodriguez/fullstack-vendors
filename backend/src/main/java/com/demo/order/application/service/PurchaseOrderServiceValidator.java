package com.demo.order.application.service;

import com.demo.order.application.port.output.PurchaseOrderSearchCriteria;

import java.util.Set;

public final class PurchaseOrderServiceValidator {
    public static final int MAX_PAGE_SIZE = 100;

    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of(
            "createdAt",
            "orderNumber",
            "amount",
            "status"
    );

    private PurchaseOrderServiceValidator() {
    }

    public static void validate(PurchaseOrderSearchCriteria criteria) {
        if (criteria.page() < 0) {
            throw new IllegalArgumentException(
                    "Page must be greater than or equal to 0"
            );
        }

        if (criteria.size() < 1 || criteria.size() > MAX_PAGE_SIZE) {
            throw new IllegalArgumentException(
                    "Size must be greater than 1 and lower than " + MAX_PAGE_SIZE
            );
        }

        if (criteria.direction() == null) {
            throw new IllegalArgumentException(
                    "Sort direction is required"
            );
        }

        if (criteria.from() != null
                && criteria.to() != null
                && criteria.from().isAfter(criteria.to())) {

            throw new IllegalArgumentException(
                    "From date cannot be after to date"
            );
        }
    }

}
