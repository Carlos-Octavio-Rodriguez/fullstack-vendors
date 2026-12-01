export interface LoginRequest{
    username: string;
    password: string;
}

export interface LoginResponse{
    username: string;
    accessToken: string;
    tokenType: string;
}

export interface AuthUser{
    userId: string;
    username: string;
    roles: string[];
}
