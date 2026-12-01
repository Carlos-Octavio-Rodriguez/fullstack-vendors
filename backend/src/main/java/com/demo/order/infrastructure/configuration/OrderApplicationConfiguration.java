package com.demo.order.infrastructure.configuration;

import com.demo.order.application.port.input.CreatePurchaseOrderUseCase;
import com.demo.order.application.port.input.SearchPurchaseOrdersUseCase;
import com.demo.order.application.port.output.PurchaseOrdersRepositoryPort;
import com.demo.order.application.service.CreatePurchaseOrderService;
import com.demo.order.application.service.SearchPurchaseOrdersService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OrderApplicationConfiguration {
    @Bean
    public CreatePurchaseOrderUseCase createPurchaseOrderUseCase(PurchaseOrdersRepositoryPort purchaseOrderRepositoryPort) {
        return new CreatePurchaseOrderService(purchaseOrderRepositoryPort);
    }

    @Bean
    public SearchPurchaseOrdersUseCase  searchPurchaseOrdersUseCase(PurchaseOrdersRepositoryPort purchaseOrderRepositoryPort) {
        return new SearchPurchaseOrdersService(purchaseOrderRepositoryPort);
    }
}
