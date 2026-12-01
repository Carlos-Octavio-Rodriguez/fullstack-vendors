import type {AuthUser} from "../types/auth.types.ts";
import {api} from "../../../lib/axios.ts";

export const getCurrentUser = async (): Promise<AuthUser> => {
    const response = await api.get("/auth/me");

    return response.data;
}