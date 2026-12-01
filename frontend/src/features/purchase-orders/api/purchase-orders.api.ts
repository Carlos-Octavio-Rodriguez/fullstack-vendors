import type {PurchaseOrderFilters, PurchaseOrderSearchResponse} from "../types/purchase-order.types.ts";
import {api} from "../../../lib/axios.ts";

export const getPurchaseOrders = async (filters: PurchaseOrderFilters): Promise<PurchaseOrderSearchResponse> => {
    const response = await api.get("/purchase-orders", {
        params: {
            filters
        }
    });

    return response.data;
}