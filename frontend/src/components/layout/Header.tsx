
import { useNavigate } from "react-router-dom";
import { useAuth } from "../../features/auth/hooks/useAuth";

export function Header() {
    const { user, logout } = useAuth();
    const navigate = useNavigate();

    const handleLogout = () => {
        logout();
        navigate("/login", { replace: true });
    };

    return (
        <header className="header">
            <span>Welcome, {user?.username}</span>

            <button onClick={handleLogout}>
                Sign out
            </button>
        </header>
    );
}
