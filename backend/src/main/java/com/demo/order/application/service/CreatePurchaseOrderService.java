package com.demo.order.application.service;

import com.demo.order.application.port.input.CreatePurchaseOrderUseCase;
import com.demo.order.application.port.output.PurchaseOrdersRepositoryPort;
import com.demo.order.domain.model.PurchaseOrder;
import com.demo.order.domain.model.PurchaseOrderStatus;

import java.time.Instant;
import java.util.UUID;

public class CreatePurchaseOrderService implements CreatePurchaseOrderUseCase {
    private final PurchaseOrdersRepositoryPort purchaseOrderPort;

    public CreatePurchaseOrderService(PurchaseOrdersRepositoryPort purchaseOrderPort) {
        this.purchaseOrderPort = purchaseOrderPort;
    }

    @Override
    public PurchaseOrderResult create(CreatePurchaseOrderCommand command) {
        Instant now =  Instant.now();

        PurchaseOrder order = new PurchaseOrder(
                UUID.randomUUID(),
                command.orderNumber(),
                command.description(),
                command.amount(),
                PurchaseOrderStatus.PENDING,
                command.ownerUserId(),
                now,
                now
        );

        var savedOrder = purchaseOrderPort.save(order);

        return new PurchaseOrderResult(
                savedOrder.id(),
                savedOrder.orderNumber(),
                savedOrder.description(),
                savedOrder.amount(),
                savedOrder.status().name(),
                savedOrder.ownerUserId()
        );
    }

}
