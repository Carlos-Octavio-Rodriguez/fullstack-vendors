package com.demo.order.infrastructure.adapter.input.rest.dto;

import com.demo.order.application.port.input.CreatePurchaseOrderUseCase;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/purchase-order")
public class CreatePurchaseOrderController {

    private final CreatePurchaseOrderUseCase purchaseOrderUseCase;

    public CreatePurchaseOrderController(
            CreatePurchaseOrderUseCase purchaseOrderUseCase
    ){
        this.purchaseOrderUseCase = purchaseOrderUseCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PurchaseOrderResponse createPurchaseOrder(
            @Valid @RequestBody PurchaseOrderRequest purchaseOrderRequest,
            @AuthenticationPrincipal Jwt jwt
    ){
        UUID ownerUserId = UUID.fromString(jwt.getSubject());

        var command = new CreatePurchaseOrderUseCase.CreatePurchaseOrderCommand(
                purchaseOrderRequest.orderNumber(),
                purchaseOrderRequest.description(),
                purchaseOrderRequest.amount(),
                ownerUserId
        );

        var result = purchaseOrderUseCase.create(command);

        return new PurchaseOrderResponse(
                result.id(),
                result.orderNumber(),
                result.description(),
                result.amount(),
                result.status(),
                result.ownerUserId()
        );

    }

}
