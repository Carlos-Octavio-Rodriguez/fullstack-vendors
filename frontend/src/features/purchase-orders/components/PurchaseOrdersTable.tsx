
import type { PurchaseOrder } from "../types/purchase-order.types";

interface PurchaseOrdersTableProps {
    orders: PurchaseOrder[];
}

const currencyFormatter = new Intl.NumberFormat("en-US", {
    style: "currency",
    currency: "USD",
});

const dateFormatter = new Intl.DateTimeFormat("en-US", {
    year: "numeric",
    month: "short",
    day: "numeric",
});

export function PurchaseOrdersTable({ orders }: PurchaseOrdersTableProps) {
    if (orders.length === 0) {
        return (
            <div className="table-empty">
                <h3>No purchase orders found</h3>
                <p>Try changing your filters or create a new purchase order.</p>
            </div>
        );
    }

    return (
        <div className="table-container">
            <table className="purchase-orders-table">
                <thead>
                <tr>
                    <th>Order Number</th>
                    <th>Description</th>
                    <th>Amount</th>
                    <th>Status</th>
                    <th>Created At</th>
                </tr>
                </thead>

                <tbody>
                {orders.map((order) => (
                    <tr key={order.id}>
                        <td className="order-number">
                            {order.orderNumber}
                        </td>

                        <td className="order-description">
                            {order.description}
                        </td>

                        <td className="order-amount">
                            {currencyFormatter.format(order.amount)}
                        </td>

                        <td>
                                <span
                                    className={`status-badge status-${order.status.toLowerCase()}`}
                                >
                                    {order.status}
                                </span>
                        </td>

                        <td className="order-date">
                            {dateFormatter.format(new Date(order.createdAt))}
                        </td>
                    </tr>
                ))}
                </tbody>
            </table>
        </div>
    );
}
