
package com.bernardomg.audit.jpa.model.test.fixture.configuration;

import java.util.Optional;

import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.data.auditing.DateTimeProvider;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.security.authentication.AuthenticationTrustResolverImpl;

import com.bernardomg.audit.jpa.model.test.fixture.AuditConstants;
import com.bernardomg.audit.jpa.model.test.fixture.model.AuditedRecordEntity;
import com.bernardomg.audit.jpa.model.test.fixture.repository.AuditedRecordRepository;
import com.bernardomg.audit.springframework.SpringSecurityAuditorAware;

@SpringBootConfiguration
@EntityScan(basePackageClasses = AuditedRecordEntity.class)
@EnableJpaRepositories(basePackageClasses = AuditedRecordRepository.class)
@EnableJpaAuditing(auditorAwareRef = "auditorAware", dateTimeProviderRef = "auditDateTimeProvider",
        modifyOnCreate = false)
public class AuditTestConfiguration {

    @Bean("auditDateTimeProvider")
    public DateTimeProvider getAuditDateTimeProvider() {
        return () -> Optional.of(AuditConstants.NOW);
    }

    @Bean("auditorAware")
    public AuditorAware<Long> getAuditorAware() {
        return new SpringSecurityAuditorAware(new AuthenticationTrustResolverImpl());
    }

}
