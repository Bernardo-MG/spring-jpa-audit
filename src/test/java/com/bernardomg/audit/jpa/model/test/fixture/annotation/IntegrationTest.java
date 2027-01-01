
package com.bernardomg.audit.jpa.model.test.fixture.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.jdbc.SqlConfig;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bernardomg.audit.jpa.model.test.fixture.configuration.AuditTestConfiguration;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@DataJpaTest(properties = { "spring.jpa.hibernate.ddl-auto=validate", "spring.sql.init.mode=always" })
@ContextConfiguration(classes = AuditTestConfiguration.class)
@SqlConfig(transactionMode = SqlConfig.TransactionMode.ISOLATED)
@Transactional(propagation = Propagation.NOT_SUPPORTED)
public @interface IntegrationTest {

}
