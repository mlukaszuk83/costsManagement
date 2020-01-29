package com.jml.cm.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.jml.cm.model.authentication.PasswordDecoder;
import com.jml.cm.model.authentication.PasswordEncoder;

@Configuration
public class BeanConfig {

	@Bean
    PasswordEncoder passwordEncoder() {
        return new PasswordEncoder();
    }
	
	@Bean
    PasswordDecoder passwordDecoder() {
        return new PasswordDecoder();
    }
}
