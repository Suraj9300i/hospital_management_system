package com.surajprojects.hospital_management_system.config;

import org.springframework.data.domain.AuditorAware;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class AuditorAwareImplementation implements AuditorAware<String> {
    @Override
    public Optional<String> getCurrentAuditor() {

        // TODO : Replace name with current user returned from authentication

        return Optional.of("Suraj Kumar Gupta");
    }
}
