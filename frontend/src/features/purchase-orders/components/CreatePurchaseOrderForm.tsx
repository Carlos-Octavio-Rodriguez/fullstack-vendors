
import { useForm } from "react-hook-form";
import { useMutation, useQueryClient } from "@tanstack/react-query";

import { createPurchaseOrder } from "../api/create-purchase-order.api";
import type { CreatePurchaseOrderRequest } from "../types/create-purchase-order.types";

export function CreatePurchaseOrderForm() {
    const queryClient = useQueryClient();

    const {
        register,
        handleSubmit,
        reset,
        formState: { errors },
    } = useForm<CreatePurchaseOrderRequest>();

    const mutation = useMutation({
        mutationFn: createPurchaseOrder,
        onSuccess: () => {
            queryClient.invalidateQueries({
                queryKey: ["purchase-orders"],
            });
            reset();
        },
    });

    const onSubmit = (data: CreatePurchaseOrderRequest) => {
        mutation.mutate(data);
    };

    return (
        <section className="create-order-card">
            <div className="create-order-header">
                <h2>Create Purchase Order</h2>
                <p>Enter the information to register a new purchase order.</p>
            </div>

            <form onSubmit={handleSubmit(onSubmit)} className="create-order-form">
                <div className="form-group">
                    <label htmlFor="orderNumber">Order Number</label>
                    <input
                        id="orderNumber"
                        type="text"
                        placeholder="e.g. PO-2026-001"
                        {...register("orderNumber", {
                            required: "Order number is required",
                            maxLength: {
                                value: 255,
                                message: "Maximum 255 characters",
                            },
                        })}
                    />
                    {errors.orderNumber && (
                        <p className="form-error" role="alert">
                            {errors.orderNumber.message}
                        </p>
                    )}
                </div>

                <div className="form-group">
                    <label htmlFor="description">Description</label>
                    <textarea
                        id="description"
                        placeholder="Describe the purchase order..."
                        rows={3}
                        {...register("description", {
                            required: "Description is required",
                            maxLength: {
                                value: 255,
                                message: "Maximum 255 characters",
                            },
                        })}
                    />
                    {errors.description && (
                        <p className="form-error" role="alert">
                            {errors.description.message}
                        </p>
                    )}
                </div>

                <div className="form-group">
                    <label htmlFor="amount">Amount</label>
                    <input
                        id="amount"
                        type="number"
                        step="0.01"
                        min="0"
                        placeholder="0.00"
                        {...register("amount", {
                            required: "Amount is required",
                            valueAsNumber: true,
                            min: {
                                value: 0,
                                message: "Amount cannot be negative",
                            },
                        })}
                    />
                    {errors.amount && (
                        <p className="form-error" role="alert">
                            {errors.amount.message}
                        </p>
                    )}
                </div>

                {mutation.isError && (
                    <p className="form-error form-feedback" role="alert">
                        {mutation.error instanceof Error
                            ? mutation.error.message
                            : "Unable to create purchase order."}
                    </p>
                )}

                {mutation.isSuccess && (
                    <p className="form-success form-feedback" role="status">
                        Purchase order created successfully.
                    </p>
                )}

                <div className="form-actions">
                    <button type="submit" disabled={mutation.isPending}>
                        {mutation.isPending ? "Creating..." : "Create Order"}
                    </button>
                </div>
            </form>
        </section>
    );
}
