import {BrowserRouter, Navigate, Route, Routes} from "react-router-dom";
import {ProtectedRoute} from "./ProtectedRoute.tsx";
import {RoleRoute} from "./RoleRoute.tsx";
import {LoginPage} from "../../features/auth/pages/LoginPage.tsx";
import {AppLayout} from "../../components/layout/AppLayout.tsx";
import {DashboardPage} from "../../features/purchase-orders/pages/Dashboard.tsx";
import {PurchaseOrdersPage} from "../../features/purchase-orders/pages/PurchaseOrdersPage.tsx";

function UnauthorizedPage() {
    return <h1>UnauthorizedPage</h1>;
}

function UsersPage() {
    return <h1>UsersPage</h1>;
}

export function AppRouter() {
    return (
        <BrowserRouter>
            <Routes>
                <Route path="/login" element={<LoginPage/>}/>
                <Route path="/unauthorized" element={<UnauthorizedPage/>}/>

                <Route element={<ProtectedRoute/>}>
                    <Route element={<AppLayout/>}>
                        <Route path="/dashboard" element={<DashboardPage/>}/>
                        <Route path="/purchase-orders" element={<PurchaseOrdersPage/>}/>

                        <Route element={<RoleRoute allowedRoles={["ROLE_ADMIN"]}/>}>
                            <Route path="/users" element={<UsersPage/>}/>
                        </Route>
                    </Route>
                </Route>

                <Route path="/" element={<Navigate to="/dashboard" replace/>}/>
                <Route path="*" element={<Navigate to="/" replace/>}/>
            </Routes>
        </BrowserRouter>
    )
}