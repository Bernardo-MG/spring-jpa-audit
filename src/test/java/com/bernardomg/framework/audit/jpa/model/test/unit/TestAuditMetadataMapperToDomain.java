
package com.bernardomg.framework.audit.jpa.model.test.unit;

import java.time.Instant;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.bernardomg.framework.audit.domain.model.AuditDetails;
import com.bernardomg.framework.audit.domain.model.AuditDetails.AuditUser;
import com.bernardomg.framework.audit.jpa.model.AuditMetadata;
import com.bernardomg.framework.audit.jpa.model.AuditMetadataMapper;
import com.bernardomg.framework.audit.jpa.model.test.configuration.model.UserAuditMetadata;

@DisplayName("AuditMetadataMapper - toDomain")
class TestAuditMetadataMapperToDomain {

    private static final Instant   CREATED_AT = Instant.parse("2020-02-01T00:00:00Z");

    private static final AuditUser CREATOR    = new AuditUser("mail2@somewhere.com", "user2", "abc");

    private static final Instant   UPDATED_AT = Instant.parse("2021-02-01T00:00:00Z");

    private static final AuditUser UPDATER    = new AuditUser("mail@somewhere.com", "username", "name");

    @Test
    @DisplayName("When metadata has timestamps and authors are supplied, then all audit details are returned")
    void testToDomain_Complete() {
        final AuditMetadata metadata;
        final AuditDetails  details;

        // GIVEN
        metadata = new UserAuditMetadata();
        metadata.setCreatedAt(CREATED_AT);
        metadata.setUpdatedAt(UPDATED_AT);

        // WHEN
        details = AuditMetadataMapper.toDomain(metadata, CREATOR, UPDATER);

        // THEN
        Assertions.assertThat(details)
            .as("Both timestamps and both authors are mapped")
            .isEqualTo(new AuditDetails(CREATED_AT, CREATOR, UPDATED_AT, UPDATER));
    }

    @Test
    @DisplayName("When audit metadata is empty, then empty audit details are returned")
    void testToDomain_Empty() {
        final AuditMetadata metadata;
        final AuditDetails  details;

        // GIVEN
        metadata = new UserAuditMetadata();

        // WHEN
        details = AuditMetadataMapper.toDomain(metadata, null, null);

        // THEN
        Assertions.assertThat(details)
            .as("The empty audit contains no timestamps or authors")
            .isEqualTo(new AuditDetails());
    }

    @Test
    @DisplayName("When audit metadata is missing, then empty audit details are returned")
    void testToDomain_Missing() {
        final AuditDetails details;

        // WHEN
        details = AuditMetadataMapper.toDomain(null, null, null);

        // THEN
        Assertions.assertThat(details)
            .as("The missing audit contains no timestamps or authors")
            .isEqualTo(new AuditDetails());
    }

}
