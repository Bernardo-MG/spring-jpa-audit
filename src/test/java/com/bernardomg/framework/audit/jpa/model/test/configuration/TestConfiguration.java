
package com.bernardomg.framework.audit.jpa.model.test.configuration;

import java.util.Optional;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.auditing.DateTimeProvider;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.security.authentication.AuthenticationTrustResolverImpl;

import com.bernardomg.framework.audit.jpa.model.test.configuration.data.constant.AuditConstants;
import com.bernardomg.framework.audit.jpa.model.test.configuration.model.AuditedRecordEntity;
import com.bernardomg.framework.audit.jpa.model.test.configuration.repository.AuditedRecordRepository;
import com.bernardomg.framework.audit.springframework.SpringSecurityAuditorAware;

@Configuration
@EntityScan(basePackageClasses = AuditedRecordEntity.class)
@EnableJpaRepositories(basePackageClasses = AuditedRecordRepository.class)
@EnableJpaAuditing(auditorAwareRef = "auditorAware", dateTimeProviderRef = "auditDateTimeProvider",
        modifyOnCreate = false)
public class TestConfiguration {

    @Bean("auditDateTimeProvider")
    public DateTimeProvider getAuditDateTimeProvider() {
        return () -> Optional.of(AuditConstants.NOW);
    }

    @Bean("auditorAware")
    public AuditorAware<Long> getAuditorAware() {
        return new SpringSecurityAuditorAware(new AuthenticationTrustResolverImpl());
    }

}
