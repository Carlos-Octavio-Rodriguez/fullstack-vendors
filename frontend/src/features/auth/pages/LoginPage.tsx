
import { Navigate } from "react-router-dom";
import { useAuth } from "../hooks/useAuth";
import { LoginForm } from "../components/LoginForm";

import "./login.css";

export function LoginPage() {
    const { isAuthenticated, isLoading } = useAuth();

    if (isLoading) {
        return (
            <main className="login-loading">
                <p>Verifying session...</p>
            </main>
        );
    }

    if (isAuthenticated) {
        return <Navigate to="/dashboard" replace />;
    }

    return (
        <main className="login-page">
            <section className="login-brand-panel">
                <div className="login-brand">
                    <div className="login-brand-icon">PM</div>
                    <span>Purchase Management</span>
                </div>

                <div className="login-brand-content">
                    <span className="login-eyebrow">
                        PROCUREMENT MANAGEMENT
                    </span>

                    <h1>
                        Manage your purchases.
                        <br />
                        Simplify your workflow.
                    </h1>

                    <p>
                        A centralized platform to manage purchase orders,
                        monitor their status and keep your procurement
                        operations organized.
                    </p>
                </div>

                <div className="login-brand-footer">
                    Purchase Management System
                </div>
            </section>

            <section className="login-form-panel">
                <div className="login-form-container">
                    <div className="login-mobile-brand">
                        Purchase Management
                    </div>

                    <div className="login-heading">
                        <span>WELCOME BACK</span>
                        <h2>Sign in to your account</h2>
                        <p>
                            Enter your credentials to access your workspace.
                        </p>
                    </div>

                    <LoginForm />

                    <p className="login-security-note">
                        Secure access to your procurement workspace.
                    </p>
                </div>
            </section>
        </main>
    );
}
