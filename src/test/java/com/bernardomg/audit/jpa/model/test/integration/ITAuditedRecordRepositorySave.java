
package com.bernardomg.audit.jpa.model.test.integration;

import java.util.List;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

import com.bernardomg.audit.jpa.model.test.fixture.AuditConstants;
import com.bernardomg.audit.jpa.model.test.fixture.annotation.AuditUsers;
import com.bernardomg.audit.jpa.model.test.fixture.annotation.ExistingAuditedRecord;
import com.bernardomg.audit.jpa.model.test.fixture.annotation.IntegrationTest;
import com.bernardomg.audit.jpa.model.test.fixture.model.AccountEntity;
import com.bernardomg.audit.jpa.model.test.fixture.model.AuditedRecordEntity;
import com.bernardomg.audit.jpa.model.test.fixture.model.UserAuditMetadata;
import com.bernardomg.audit.jpa.model.test.fixture.repository.AuditedRecordRepository;
import com.bernardomg.audit.springframework.AuditablePrincipal;

@IntegrationTest
@DisplayName("AuditedRecordRepository - save")
class ITAuditedRecordRepositorySave {

    private static void authenticate(final Long id) {
        final AuditablePrincipal principal;

        principal = () -> id;

        SecurityContextHolder.getContext()
            .setAuthentication(UsernamePasswordAuthenticationToken.authenticated(principal, null, List.of()));
    }

    @Autowired
    private AuditedRecordRepository repository;

    @AfterEach
    void tearDown() {
        SecurityContextHolder.clearContext();
    }

    @Test
    @DisplayName("When an authenticated user updates a record, then the creation timestamp is retained")
    @ExistingAuditedRecord
    void testSave_Existing_CreatedAt() {
        final AuditedRecordEntity record;
        final AuditedRecordEntity saved;
        final UserAuditMetadata   audit;

        // GIVEN
        authenticate(AuditConstants.UPDATER_ID);

        record = repository.findById(AuditConstants.RECORD_ID)
            .orElseThrow();
        record.setDescription(AuditConstants.UPDATED_DESCRIPTION);

        // WHEN
        saved = repository.save(record);

        // THEN
        audit = repository.findById(saved.getId())
            .orElseThrow()
            .getAudit();

        Assertions.assertThat(audit.getCreatedAt())
            .as("The original inherited creation timestamp is retained")
            .isEqualTo(AuditConstants.CREATED_AT);
    }

    @Test
    @DisplayName("When a different user updates a record, then the creator relationship is retained")
    @ExistingAuditedRecord
    void testSave_Existing_CreatedBy() {
        final AuditedRecordEntity record;
        final AuditedRecordEntity saved;
        final UserAuditMetadata   audit;

        // GIVEN
        authenticate(AuditConstants.UPDATER_ID);

        record = repository.findById(AuditConstants.RECORD_ID)
            .orElseThrow();
        record.setDescription(AuditConstants.UPDATED_DESCRIPTION);

        // WHEN
        saved = repository.save(record);

        // THEN
        audit = repository.findById(saved.getId())
            .orElseThrow()
            .getAudit();

        Assertions.assertThat(audit.getCreatedBy())
            .as("The original creator is readable after the update")
            .extracting(AccountEntity::getName)
            .isEqualTo(AuditConstants.CREATOR_NAME);
    }

    @Test
    @DisplayName("When a different user updates a record, then the creator identifier is retained")
    @ExistingAuditedRecord
    void testSave_Existing_CreatedById() {
        final AuditedRecordEntity record;
        final AuditedRecordEntity saved;
        final UserAuditMetadata   audit;

        // GIVEN
        authenticate(AuditConstants.UPDATER_ID);

        record = repository.findById(AuditConstants.RECORD_ID)
            .orElseThrow();
        record.setDescription(AuditConstants.UPDATED_DESCRIPTION);

        // WHEN
        saved = repository.save(record);

        // THEN
        audit = repository.findById(saved.getId())
            .orElseThrow()
            .getAudit();

        Assertions.assertThat(audit.getCreatedById())
            .as("The original creator identifier is retained")
            .isEqualTo(AuditConstants.CREATOR_ID);
    }

    @Test
    @DisplayName("When an authenticated user updates a record, then the update timestamp is stored")
    @ExistingAuditedRecord
    void testSave_Existing_UpdatedAt() {
        final AuditedRecordEntity record;
        final AuditedRecordEntity saved;
        final UserAuditMetadata   audit;

        // GIVEN
        authenticate(AuditConstants.UPDATER_ID);

        record = repository.findById(AuditConstants.RECORD_ID)
            .orElseThrow();
        record.setDescription(AuditConstants.UPDATED_DESCRIPTION);

        // WHEN
        saved = repository.save(record);

        // THEN
        audit = repository.findById(saved.getId())
            .orElseThrow()
            .getAudit();

        Assertions.assertThat(audit.getUpdatedAt())
            .as("The inherited update timestamp is persisted")
            .isEqualTo(AuditConstants.NOW);
    }

    @Test
    @DisplayName("When an authenticated user updates a record, then the updater relationship is readable")
    @ExistingAuditedRecord
    void testSave_Existing_UpdatedBy() {
        final AuditedRecordEntity record;
        final AuditedRecordEntity saved;
        final UserAuditMetadata   audit;

        // GIVEN
        authenticate(AuditConstants.UPDATER_ID);

        record = repository.findById(AuditConstants.RECORD_ID)
            .orElseThrow();
        record.setDescription(AuditConstants.UPDATED_DESCRIPTION);

        // WHEN
        saved = repository.save(record);

        // THEN
        audit = repository.findById(saved.getId())
            .orElseThrow()
            .getAudit();

        Assertions.assertThat(audit.getUpdatedBy())
            .as("The updater is obtained from the application-specific account table")
            .extracting(AccountEntity::getName)
            .isEqualTo(AuditConstants.UPDATER_NAME);
    }

    @Test
    @DisplayName("When an authenticated user updates a record, then the updater identifier is stored")
    @ExistingAuditedRecord
    void testSave_Existing_UpdatedById() {
        final AuditedRecordEntity record;
        final AuditedRecordEntity saved;
        final UserAuditMetadata   audit;

        // GIVEN
        authenticate(AuditConstants.UPDATER_ID);

        record = repository.findById(AuditConstants.RECORD_ID)
            .orElseThrow();
        record.setDescription(AuditConstants.UPDATED_DESCRIPTION);

        // WHEN
        saved = repository.save(record);

        // THEN
        audit = repository.findById(saved.getId())
            .orElseThrow()
            .getAudit();

        Assertions.assertThat(audit.getUpdatedById())
            .as("The inherited updater identifier is persisted")
            .isEqualTo(AuditConstants.UPDATER_ID);
    }

    @Test
    @DisplayName("When a record is created without authentication, then the creation timestamp is stored")
    @AuditUsers
    void testSave_New_Anonymous_CreatedAt() {
        final AuditedRecordEntity record;
        final AuditedRecordEntity saved;
        final UserAuditMetadata   audit;

        // GIVEN
        SecurityContextHolder.clearContext();

        record = new AuditedRecordEntity();
        record.setDescription(AuditConstants.DESCRIPTION);

        // WHEN
        saved = repository.save(record);

        // THEN
        audit = repository.findById(saved.getId())
            .orElseThrow()
            .getAudit();

        Assertions.assertThat(audit.getCreatedAt())
            .as("Creation timestamps do not require authentication")
            .isEqualTo(AuditConstants.NOW);
    }

    @Test
    @DisplayName("When a record is created without authentication, then the creator identifier is absent")
    @AuditUsers
    void testSave_New_Anonymous_CreatedById() {
        final AuditedRecordEntity record;
        final AuditedRecordEntity saved;
        final UserAuditMetadata   audit;

        // GIVEN
        SecurityContextHolder.clearContext();

        record = new AuditedRecordEntity();
        record.setDescription(AuditConstants.DESCRIPTION);

        // WHEN
        saved = repository.save(record);

        // THEN
        audit = repository.findById(saved.getId())
            .orElseThrow()
            .getAudit();

        Assertions.assertThat(audit.getCreatedById())
            .as("No creator identifier is stored without authentication")
            .isNull();
    }

    @Test
    @DisplayName("When an authenticated user creates a record, then the creation timestamp is stored")
    @AuditUsers
    void testSave_New_CreatedAt() {
        final AuditedRecordEntity record;
        final AuditedRecordEntity saved;
        final UserAuditMetadata   audit;

        // GIVEN
        authenticate(AuditConstants.CREATOR_ID);

        record = new AuditedRecordEntity();
        record.setDescription(AuditConstants.DESCRIPTION);

        // WHEN
        saved = repository.save(record);

        // THEN
        audit = repository.findById(saved.getId())
            .orElseThrow()
            .getAudit();

        Assertions.assertThat(audit.getCreatedAt())
            .as("The inherited creation timestamp is persisted")
            .isEqualTo(AuditConstants.NOW);
    }

    @Test
    @DisplayName("When an authenticated user creates a record, then the creator relationship is readable")
    @AuditUsers
    void testSave_New_CreatedBy() {
        final AuditedRecordEntity record;
        final AuditedRecordEntity saved;
        final UserAuditMetadata   audit;

        // GIVEN
        authenticate(AuditConstants.CREATOR_ID);

        record = new AuditedRecordEntity();
        record.setDescription(AuditConstants.DESCRIPTION);

        // WHEN
        saved = repository.save(record);

        // THEN
        audit = repository.findById(saved.getId())
            .orElseThrow()
            .getAudit();

        Assertions.assertThat(audit.getCreatedBy())
            .as("The creator is obtained from the application-specific account table")
            .extracting(AccountEntity::getName)
            .isEqualTo(AuditConstants.CREATOR_NAME);
    }

    @Test
    @DisplayName("When an authenticated user creates a record, then the creator identifier is stored")
    @AuditUsers
    void testSave_New_CreatedById() {
        final AuditedRecordEntity record;
        final AuditedRecordEntity saved;
        final UserAuditMetadata   audit;

        // GIVEN
        authenticate(AuditConstants.CREATOR_ID);

        record = new AuditedRecordEntity();
        record.setDescription(AuditConstants.DESCRIPTION);

        // WHEN
        saved = repository.save(record);

        // THEN
        audit = repository.findById(saved.getId())
            .orElseThrow()
            .getAudit();

        Assertions.assertThat(audit.getCreatedById())
            .as("The inherited creator identifier is persisted")
            .isEqualTo(AuditConstants.CREATOR_ID);
    }

    @Test
    @DisplayName("When a record is created, then the update timestamp is absent")
    @AuditUsers
    void testSave_New_UpdatedAt() {
        final AuditedRecordEntity record;
        final AuditedRecordEntity saved;
        final UserAuditMetadata   audit;

        // GIVEN
        authenticate(AuditConstants.CREATOR_ID);

        record = new AuditedRecordEntity();
        record.setDescription(AuditConstants.DESCRIPTION);

        // WHEN
        saved = repository.save(record);

        // THEN
        audit = repository.findById(saved.getId())
            .orElseThrow()
            .getAudit();

        Assertions.assertThat(audit.getUpdatedAt())
            .as("The update timestamp is not set on creation")
            .isNull();
    }

    @Test
    @DisplayName("When a record is created, then the updater identifier is absent")
    @AuditUsers
    void testSave_New_UpdatedById() {
        final AuditedRecordEntity record;
        final AuditedRecordEntity saved;
        final UserAuditMetadata   audit;

        // GIVEN
        authenticate(AuditConstants.CREATOR_ID);

        record = new AuditedRecordEntity();
        record.setDescription(AuditConstants.DESCRIPTION);

        // WHEN
        saved = repository.save(record);

        // THEN
        audit = repository.findById(saved.getId())
            .orElseThrow()
            .getAudit();

        Assertions.assertThat(audit.getUpdatedById())
            .as("The updater identifier is not set on creation")
            .isNull();
    }

}
