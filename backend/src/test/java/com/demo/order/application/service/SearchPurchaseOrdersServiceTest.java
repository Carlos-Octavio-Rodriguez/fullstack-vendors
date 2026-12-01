package com.demo.order.application.service;

import com.demo.order.application.port.input.SearchPurchaseOrdersUseCase;
import com.demo.order.application.port.output.PurchaseOrderSearchCriteria;
import com.demo.order.application.port.output.PurchaseOrderSearchResult;
import com.demo.order.application.port.output.PurchaseOrdersRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Set;
import java.util.UUID;

@ExtendWith(MockitoExtension.class)
public class SearchPurchaseOrdersServiceTest {

    @Mock
    private PurchaseOrdersRepositoryPort purchaseOrdersRepositoryPort;

    private SearchPurchaseOrdersService searchService;

    @BeforeEach
    void setUp() {
        searchService = new SearchPurchaseOrdersService(purchaseOrdersRepositoryPort);
    }

    @Test
    void shouldFilterOrdersByAuthenticatedUserWhenRoleIsUer() {
        UUID userId = UUID.randomUUID();

        var criteria = new PurchaseOrderSearchCriteria(
                null,
                null,
                null,
                null,
                null,
                0,
                10,
                "createdAt",
                PurchaseOrderSearchCriteria.SortDirection.ASC
        );

        var command = new SearchPurchaseOrdersUseCase.SearchPurchaseOrdersCommand(
                userId,
                Set.of("ROLE_USER"),
                criteria
        );

        var expectedResult = new PurchaseOrderSearchResult(
                List.of(),
                0,
                10,
                0,
                0
        );

        when(purchaseOrdersRepositoryPort.search(
                any()
        )).thenReturn(expectedResult);

        var result = searchService.search(command);

        assertEquals(expectedResult, result);

        verify(purchaseOrdersRepositoryPort).search(
                org.mockito.ArgumentMatchers.argThat(
                        receivedCriteria -> userId.equals(receivedCriteria.ownerUserId())
                )
        );
    }

    @Test
    void shouldNotFilterByOwnerWhenRoleIsAdmin() {
        var criteria = new PurchaseOrderSearchCriteria(
                null,
                null,
                null,
                null,
                null,
                0,
                10,
                "createdAt",
                PurchaseOrderSearchCriteria.SortDirection.DESC
        );

        var command = new SearchPurchaseOrdersUseCase.SearchPurchaseOrdersCommand(
                UUID.randomUUID(),
                Set.of("ROLE_ADMIN"),
                criteria
        );

        var expectedResult = new PurchaseOrderSearchResult(
                List.of(),
                0,
                10,
                0,
                0
        );

        when(purchaseOrdersRepositoryPort.search(any()))
                .thenReturn(expectedResult);

        var result = searchService.search(command);

        assertEquals(expectedResult, result);

        verify(purchaseOrdersRepositoryPort).search(
                org.mockito.ArgumentMatchers.argThat(
                        receivedCriteria ->
                                receivedCriteria.ownerUserId() == null
                )
        );
    }

}
