
import { useAuth } from "../../auth/hooks/useAuth";

export function DashboardPage() {
    const { user } = useAuth();

    const isAdmin = user?.roles.includes("ROLE_ADMIN");

    return (
        <section>
            <h1>Dashboard</h1>

            <p>
                Welcome back, {user?.username}.
            </p>

            <div className="dashboard-grid">
                <article className="dashboard-card">
                    <h3>Purchase Orders</h3>
                    <p>Manage and track your purchase orders.</p>
                </article>

                {isAdmin && (
                    <article className="dashboard-card">
                        <h3>User Management</h3>
                        <p>Manage application users.</p>
                    </article>
                )}
            </div>
        </section>
    );
}
