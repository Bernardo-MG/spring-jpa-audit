
package com.bernardomg.audit.jpa.model.test.fixture.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import org.springframework.test.context.jdbc.Sql;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Sql(scripts = { "/db/queries/audit/reset.sql", "/db/queries/audit/users.sql", "/db/queries/audit/record.sql" })
@Sql(scripts = "/db/queries/audit/reset.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
public @interface ExistingAuditedRecord {

}
