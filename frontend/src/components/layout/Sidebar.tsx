
import { NavLink } from "react-router-dom";
import { useAuth } from "../../features/auth/hooks/useAuth";

export function Sidebar() {
    const { user } = useAuth();

    const isAdmin = user?.roles.includes("ROLE_ADMIN");

    return (
        <aside className="sidebar">
            <h2>Purchase Management</h2>

            <nav>
                <NavLink to="/dashboard">Dashboard</NavLink>
                <NavLink to="/purchase-orders">Purchase Orders</NavLink>

                {isAdmin && (
                    <NavLink to="/users">Users</NavLink>
                )}
            </nav>
        </aside>
    );
}
