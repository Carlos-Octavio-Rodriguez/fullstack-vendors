package com.demo.order.infrastructure.configuration;

import com.demo.order.infrastructure.adapter.output.persistence.mapper.PurchaseOrderPersistenceMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PurchaseOrderPersistenceConfiguration {

    @Bean
    public PurchaseOrderPersistenceMapper purchaseOrderPersistenceMapper() {
        return new PurchaseOrderPersistenceMapper();
    }

}