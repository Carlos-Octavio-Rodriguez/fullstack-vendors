export type PurchaseOrderStatus =
    | "PENDING"
    | "REJECTED"
    | "CANCELLED"
    | "APPROVED"
    | "PAID";

export interface PurchaseOrder {
    id: string;
    status: PurchaseOrderStatus;
    orderNumber: string;
    createdAt: string;
    amount: number;
    description: string;
    ownerUserId: string;
}

export interface PurchaseOrderFilters {
    status?: PurchaseOrderStatus;
    orderNumber?: string;
    from?: string;
    to?: string;
    page: number;
    size: number;
    sortBy: string;
    direction: "ASC" | "DESC";
}

export interface PurchaseOrderSearchResponse {
    items: PurchaseOrder[];
    page: number;
    size: number;
    totalElements: number;
    totalPages: number;
}