package com.demo.order.application.port.output;

import java.util.List;

public record PurchaseOrderSearchResult(
        List<PurchaseOrderSummary> items,
        int page,
        int size,
        long totalElements,
        int totalPages
) {
}
