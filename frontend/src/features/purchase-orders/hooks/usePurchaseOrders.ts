import type {PurchaseOrderFilters} from "../types/purchase-order.types.ts";
import {useQuery} from "@tanstack/react-query";
import {getPurchaseOrders} from "../api/purchase-orders.api.ts";

export const usePurchaseOrders = (filters: PurchaseOrderFilters) => {
    return useQuery({
        queryKey: ['purchase-orders', filters],
        queryFn:()=>getPurchaseOrders(filters),
    })
}