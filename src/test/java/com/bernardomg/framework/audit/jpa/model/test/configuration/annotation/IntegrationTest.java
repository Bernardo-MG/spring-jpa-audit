
package com.bernardomg.framework.audit.jpa.model.test.configuration.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import com.bernardomg.framework.audit.jpa.model.test.TestApplication;

@SpringBootTest(classes = TestApplication.class)
@ActiveProfiles("test")
@Transactional
@Rollback
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@Documented
public @interface IntegrationTest {

}
