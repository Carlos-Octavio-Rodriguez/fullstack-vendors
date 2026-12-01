export interface CreatePurchaseOrderRequest{
    orderNumber: string;
    description: string;
    amount: number;
}

export interface CreatePurchaseOrderResponse{
    id: string;
    orderNumber: string;
    description: string;
    amount: number;
    status: string;
    ownerUserId: string;
}