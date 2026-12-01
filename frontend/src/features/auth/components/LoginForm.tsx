
import { useState } from "react";
import { useNavigate } from "react-router-dom";
import { useAuth } from "../hooks/useAuth";

export function LoginForm() {
    const { login } = useAuth();
    const navigate = useNavigate();

    const [username, setUsername] = useState("");
    const [password, setPassword] = useState("");
    const [error, setError] = useState("");
    const [isSubmitting, setIsSubmitting] = useState(false);

    const handleSubmit = async (
        event: React.FormEvent<HTMLFormElement>
    ) => {
        event.preventDefault();
        setError("");
        setIsSubmitting(true);

        try {
            await login({ username, password });
            navigate("/dashboard", { replace: true });
        } catch {
            setError("Invalid username or password.");
        } finally {
            setIsSubmitting(false);
        }
    };

    return (
        <form className="login-form" onSubmit={handleSubmit}>
            <div className="login-input-group">
                <label htmlFor="username">Username</label>

                <input
                    id="username"
                    type="text"
                    placeholder="Enter your username"
                    value={username}
                    onChange={(event) => setUsername(event.target.value)}
                    autoComplete="username"
                    required
                    disabled={isSubmitting}
                />
            </div>

            <div className="login-input-group">
                <label htmlFor="password">Password</label>

                <input
                    id="password"
                    type="password"
                    placeholder="Enter your password"
                    value={password}
                    onChange={(event) => setPassword(event.target.value)}
                    autoComplete="current-password"
                    required
                    disabled={isSubmitting}
                />
            </div>

            {error && (
                <div className="login-error" role="alert">
                    {error}
                </div>
            )}

            <button
                className="login-submit-button"
                type="submit"
                disabled={isSubmitting}
            >
                {isSubmitting ? "Signing in..." : "Sign in"}
            </button>
        </form>
    );
}
