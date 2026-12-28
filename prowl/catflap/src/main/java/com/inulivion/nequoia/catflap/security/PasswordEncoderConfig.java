package com.inulivion.nequoia.catflap.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class PasswordEncoderConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        // {bcrypt}や{noop}などの接頭辞を見て、照合する方式を選ぶ
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }
}
