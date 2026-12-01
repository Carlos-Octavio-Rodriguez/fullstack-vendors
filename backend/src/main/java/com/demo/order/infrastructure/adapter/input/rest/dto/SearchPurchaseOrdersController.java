package com.demo.order.infrastructure.adapter.input.rest.dto;

import com.demo.order.application.port.input.SearchPurchaseOrdersUseCase;
import com.demo.order.application.port.output.PurchaseOrderSearchCriteria;
import com.demo.order.domain.model.PurchaseOrderStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Set;
import java.util.UUID;

@RequestMapping("/api/purchase-orders")
@RestController
public class SearchPurchaseOrdersController {

    private final SearchPurchaseOrdersUseCase searchPurchaseOrdersUseCase;

    public SearchPurchaseOrdersController(SearchPurchaseOrdersUseCase searchPurchaseOrdersUseCase) {
        this.searchPurchaseOrdersUseCase = searchPurchaseOrdersUseCase;
    }


    @GetMapping
    public PurchaseOrderSearchResponse searchPurchaseOrders(
            @RequestParam(required = false) PurchaseOrderStatus status,
            @RequestParam(required = false) String orderNumber,
            @RequestParam(required = false) Instant from,
            @RequestParam(required = false) Instant to,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "ASC") PurchaseOrderSearchCriteria.SortDirection direction,
            @AuthenticationPrincipal Jwt jwt
    ) {
        UUID authenticatedUserID = UUID.fromString(jwt.getSubject());

        Set<String> roles = Set.copyOf(jwt.getClaimAsStringList("roles"));

        var criteria = new PurchaseOrderSearchCriteria(
                null,
                status,
                orderNumber,
                from,
                to,
                page,
                size,
                sortBy,
                direction
        );

        var command = new SearchPurchaseOrdersUseCase.SearchPurchaseOrdersCommand(
                authenticatedUserID,
                roles,
                criteria
        );

        var result = searchPurchaseOrdersUseCase.search(command);

        return PurchaseOrderSearchResponse.from(result);
    }

}
