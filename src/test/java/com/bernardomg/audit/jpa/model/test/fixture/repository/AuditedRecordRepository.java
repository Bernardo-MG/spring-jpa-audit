
package com.bernardomg.audit.jpa.model.test.fixture.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import com.bernardomg.audit.jpa.model.test.fixture.model.AuditedRecordEntity;

public interface AuditedRecordRepository extends JpaRepository<AuditedRecordEntity, Long> {

    @Override
    @EntityGraph(attributePaths = { "audit.createdBy", "audit.updatedBy" })
    public Optional<AuditedRecordEntity> findById(Long id);

}
