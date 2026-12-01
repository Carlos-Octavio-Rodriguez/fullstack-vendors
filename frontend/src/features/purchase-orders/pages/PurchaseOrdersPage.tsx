
import { useState } from "react";

import { PurchaseOrdersTable } from "../components/PurchaseOrdersTable";
import { CreatePurchaseOrderForm } from "../components/CreatePurchaseOrderForm";
import { usePurchaseOrders } from "../hooks/usePurchaseOrders";

import type {
    PurchaseOrderFilters,
    PurchaseOrderStatus,
} from "../types/purchase-order.types";

import "../purchase-orders.css";

const initialFilters: PurchaseOrderFilters = {
    page: 0,
    size: 10,
    sortBy: "createdAt",
    direction: "DESC",
};

export function PurchaseOrdersPage() {
    const [filters, setFilters] = useState(initialFilters);

    const { data, isPending, isError, error } = usePurchaseOrders(filters);

    const handleStatusChange = (status: string) => {
        setFilters((current) => ({
            ...current,
            status: status ? (status as PurchaseOrderStatus) : undefined,
            page: 0,
        }));
    };

    const handleSearchChange = (orderNumber: string) => {
        setFilters((current) => ({
            ...current,
            orderNumber: orderNumber || undefined,
            page: 0,
        }));
    };

    const clearFilters = () => {
        setFilters(initialFilters);
    };

    return (
        <section className="purchase-orders-page">
            <div className="purchase-orders-header">
                <div>
                    <h1>Purchase Orders</h1>
                    <p>Manage, track and create your purchase orders.</p>
                </div>

                <div className="orders-counter">
                    <span>Total orders</span>
                    <strong>{data?.totalElements ?? 0}</strong>
                </div>
            </div>

            <CreatePurchaseOrderForm />

            <section className="orders-list-section">
                <div className="orders-list-header">
                    <div>
                        <h2>All Purchase Orders</h2>
                        <p>View and manage your registered orders.</p>
                    </div>
                </div>

                <div className="purchase-order-filters">
                    <input
                        type="text"
                        placeholder="Search by order number..."
                        value={filters.orderNumber ?? ""}
                        onChange={(event) =>
                            handleSearchChange(event.target.value)
                        }
                    />

                    <select
                        value={filters.status ?? ""}
                        onChange={(event) =>
                            handleStatusChange(event.target.value)
                        }
                    >
                        <option value="">All statuses</option>
                        <option value="PENDING">Pending</option>
                        <option value="APPROVED">Approved</option>
                        <option value="REJECTED">Rejected</option>
                        <option value="CANCELLED">Cancelled</option>
                        <option value="PAID">Paid</option>
                    </select>

                    <button
                        type="button"
                        className="clear-filters-button"
                        onClick={clearFilters}
                    >
                        Clear filters
                    </button>
                </div>

                {isPending && (
                    <p className="orders-loading">
                        Loading purchase orders...
                    </p>
                )}

                {isError && (
                    <p className="orders-error" role="alert">
                        {error instanceof Error
                            ? error.message
                            : "Unable to load orders."}
                    </p>
                )}

                {data && (
                    <>
                        <PurchaseOrdersTable orders={data.items} />

                        <div className="pagination">
                            <span>
                                Page {data.totalPages === 0 ? 0 : data.page + 1} of{" "}
                                {data.totalPages}
                            </span>

                            <div className="pagination-actions">
                                <button
                                    disabled={filters.page === 0}
                                    onClick={() =>
                                        setFilters((current) => ({
                                            ...current,
                                            page: current.page - 1,
                                        }))
                                    }
                                >
                                    Previous
                                </button>

                                <button
                                    disabled={
                                        filters.page + 1 >= data.totalPages
                                    }
                                    onClick={() =>
                                        setFilters((current) => ({
                                            ...current,
                                            page: current.page + 1,
                                        }))
                                    }
                                >
                                    Next
                                </button>
                            </div>
                        </div>
                    </>
                )}
            </section>
        </section>
    );
}
