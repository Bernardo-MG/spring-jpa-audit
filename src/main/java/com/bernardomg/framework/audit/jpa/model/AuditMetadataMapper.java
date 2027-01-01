
package com.bernardomg.framework.audit.jpa.model;

import com.bernardomg.framework.audit.domain.model.AuditDetails;
import com.bernardomg.framework.audit.domain.model.AuditDetails.AuditUser;

/**
 * Converts common audit metadata and application-supplied authors to domain details.
 */
public final class AuditMetadataMapper {

    public static final AuditDetails toDomain(final AuditMetadata audit, final AuditUser createdBy,
            final AuditUser updatedBy) {
        final AuditDetails details;

        if (audit == null) {
            details = new AuditDetails();
        } else {
            details = new AuditDetails(audit.getCreatedAt(), createdBy, audit.getUpdatedAt(), updatedBy);
        }

        return details;
    }

    private AuditMetadataMapper() {
        super();
    }

}
