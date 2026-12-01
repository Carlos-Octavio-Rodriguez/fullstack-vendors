
package com.demo.auth.infrastructure.adapter.output.security;

import com.demo.auth.application.port.output.AuthenticationPort;
import com.demo.auth.application.port.output.AuthenticationPort.AuthenticatedUser;
import com.demo.user.infrastructure.adapter.input.security.CustomUserDetails;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;

@Component
public class SpringSecurityAuthenticationAdapter implements AuthenticationPort {

    private final AuthenticationManager authenticationManager;

    public SpringSecurityAuthenticationAdapter(
            AuthenticationManager authenticationManager
    ) {
        this.authenticationManager = authenticationManager;
    }

    @Override
    public AuthenticatedUser authenticate(String username, String password) {

        var authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password)
        );

        var principal = (CustomUserDetails) authentication.getPrincipal();

        var roles = principal.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .toList();

        return new AuthenticatedUser(
                principal.getUserId(),
                principal.getUsername(),
                roles
        );
    }
}
