package com.demo.auth.application.port.output;

import java.util.List;
import java.util.UUID;

public interface AuthenticationPort {
    AuthenticatedUser authenticate(String username, String password);

    record AuthenticatedUser(
            UUID userId,
            String username,
            List<String> roles
    ){}
}
