package com.demo.auth.application.port.output;

import java.util.List;
import java.util.UUID;

public interface TokenProviderPort {
    String generateAccessToken(UUID userId, String username, List<String> roles);
}
