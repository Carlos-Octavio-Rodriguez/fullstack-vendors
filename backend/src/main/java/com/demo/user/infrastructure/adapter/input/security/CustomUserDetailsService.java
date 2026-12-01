package com.demo.user.infrastructure.adapter.input.security;

import com.demo.user.application.port.output.RoleRepositoryPort;
import com.demo.user.application.port.output.UserRepositoryPort;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepositoryPort userRepository;
    private final RoleRepositoryPort roleRepository;

    public CustomUserDetailsService(
            UserRepositoryPort userRepository,
            RoleRepositoryPort  roleRepository
    ){
        this.userRepository = userRepository;
        this.roleRepository =  roleRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) {

        var user = userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException(
                                "User not found with username: " + username
                        )
                );

        var role = roleRepository.findById(user.roleId())
                .orElseThrow(() ->
                        new UsernameNotFoundException(
                                "Role not found"
                        )
                );

        return new CustomUserDetails(
                user.id(),
                user.username(),
                user.password(),
                java.util.List.of(
                        new SimpleGrantedAuthority(role.name())
                ),
                user.enabled()
        );
    }
}
