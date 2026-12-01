import {useAuth} from "../../features/auth/hooks/useAuth.tsx";
import {Navigate, Outlet} from "react-router-dom";

export function ProtectedRoute() {
    const { isLoading, isAuthenticated } = useAuth();

    if (isLoading){
        return <div>Loading...</div>;
    }

    if(!isAuthenticated){
        return <Navigate to="/login" replace />;
    }

    return <Outlet/>;
}