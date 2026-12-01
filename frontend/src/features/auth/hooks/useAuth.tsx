import type {AuthUser, LoginRequest} from "../types/auth.types.ts";
import {createContext, type ReactNode, useContext, useEffect, useState} from "react";
import {getCurrentUser} from "../api/auth-me.api.ts";
import {login as loginApi} from "../api/auth.api.ts";

interface AuthContextType {
    user: AuthUser | null;
    isAuthenticated: boolean;
    isLoading: boolean;
    login: (credentials: LoginRequest) => Promise<void>;
    logout: () => void;
}

const AuthContext = createContext<AuthContextType | null>(null);

export function AuthProvider({children}: { children: ReactNode }) {
    const [user, setUser] = useState<AuthUser | null>(null);
    const [loading, setLoading] = useState(true);

    const logout = () => {
        localStorage.removeItem("accessToken");
        setUser(null);
    }

    const login = async (credentials: LoginRequest) => {
        const response = await loginApi(credentials);

        localStorage.setItem("accessToken", response.accessToken);

        try {
            const currentUser = await getCurrentUser();
            setUser(currentUser);
        } catch (e) {
            localStorage.removeItem("accessToken");
            setUser(null);
            throw e;
        }
    }

    useEffect(() => {
        const initAuth = async () => {
            const token = localStorage.getItem("accessToken");

            if (!token) {
                setLoading(false);
                return;
            }

            try {
                const currentUser = await getCurrentUser();
                setUser(currentUser);
            } catch {
                localStorage.removeItem("accessToken");
                setUser(null);
            } finally {
                setLoading(false);
            }
        }

        initAuth();
    }, []);

    return (
        <AuthContext.Provider
            value={{
                user,
                isAuthenticated: user !== null,
                isLoading: loading,
                login,
                logout
            }}
        >
            {children}
        </AuthContext.Provider>
    )
}

export function useAuth() {
    const context = useContext(AuthContext);
    if (!context) {
        throw new Error("useAuth must be used within a AuthProvider");
    }
    return context;
}