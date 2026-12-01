
import type {
    CreatePurchaseOrderRequest,
    CreatePurchaseOrderResponse,
} from "../types/create-purchase-order.types";

import { api } from "../../../lib/axios";

export const createPurchaseOrder = async (
    order: CreatePurchaseOrderRequest
): Promise<CreatePurchaseOrderResponse> => {
    const response = await api.post<CreatePurchaseOrderResponse>(
        "/purchase-order",
        order
    );

    return response.data;
};
