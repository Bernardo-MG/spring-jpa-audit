
package com.bernardomg.framework.audit.jpa.model.test.configuration.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.bernardomg.framework.audit.jpa.model.test.configuration.model.AuditedRecordEntity;
import com.bernardomg.framework.audit.jpa.model.test.configuration.model.UserAuditMetadata;

public interface AuditedRecordRepository extends JpaRepository<AuditedRecordEntity, Long> {

    @Query("""
            SELECT r.audit
            FROM AuditedRecord r
            WHERE r.id = :id
            """)
    public Optional<UserAuditMetadata> findAuditById(@Param("id") Long id);

}
