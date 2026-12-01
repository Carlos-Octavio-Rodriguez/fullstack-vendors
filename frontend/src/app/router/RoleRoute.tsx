import {useAuth} from "../../features/auth/hooks/useAuth.tsx";
import {Navigate, Outlet} from "react-router-dom";

interface RoleRouteProps {
    allowedRoles: string[];
}

export function RoleRoute({allowedRoles}: RoleRouteProps) {
    const {user} = useAuth();

    const hasPermission = user?.roles.some(
        (role) => allowedRoles.includes(role)
    );

    if (!hasPermission) {
        return <Navigate to="/unauthorized" replace />;
    }

    return <Outlet/>;
}