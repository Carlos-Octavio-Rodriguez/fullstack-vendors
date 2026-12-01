import type {LoginRequest, LoginResponse} from "../types/auth.types.ts";
import {api} from "../../../lib/axios.ts"

export const login = async (
    credentials: LoginRequest
): Promise<LoginResponse> => {
    const response = await api.post<LoginResponse>(
        "/auth/login",
        credentials,
    );

    return response.data;
}