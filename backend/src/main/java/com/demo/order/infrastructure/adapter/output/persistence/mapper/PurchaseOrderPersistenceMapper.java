package com.demo.order.infrastructure.adapter.output.persistence.mapper;

import com.demo.order.domain.model.PurchaseOrder;
import com.demo.order.infrastructure.adapter.output.persistence.entity.PurchaseOrderEntity;

public class PurchaseOrderPersistenceMapper {

    public PurchaseOrderEntity toEntity(PurchaseOrder purchaseOrder) {
        var entity = new PurchaseOrderEntity();

        entity.setAmount(purchaseOrder.amount());
        entity.setDescription(purchaseOrder.description());
        entity.setId(purchaseOrder.id());
        entity.setCreatedAt(purchaseOrder.createdAt());
        entity.setUpdatedAt(purchaseOrder.updatedAt());
        entity.setStatus(purchaseOrder.status());
        entity.setOrderNumber(purchaseOrder.orderNumber());
        entity.setOwnerUserId(purchaseOrder.ownerUserId());

        return entity;
    }

    public PurchaseOrder toDomain(PurchaseOrderEntity entity) {
        return new PurchaseOrder(
                entity.getId(),
                entity.getOrderNumber(),
                entity.getDescription(),
                entity.getAmount(),
                entity.getStatus(),
                entity.getOwnerUserId(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
