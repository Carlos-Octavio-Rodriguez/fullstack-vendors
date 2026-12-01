package com.demo.user.application.port.output;

public interface PasswordEncoderPort {
    String encode(String rawPassword);
}
