import './layout.css'
import { Outlet } from "react-router-dom";
import { Sidebar } from "./Sidebar";
import { Header } from "./Header";

export function AppLayout() {
    return (
        <div className="app-layout">
            <Sidebar />

            <div className="main-container">
                <Header />

                <main className="content">
                    <Outlet />
                </main>
            </div>
        </div>
    );
}
