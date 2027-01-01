
package com.bernardomg.framework.audit.domain.model;

import java.time.Instant;

public record AuditDetails(Instant createdAt, AuditUser createdBy, Instant updatedAt, AuditUser updatedBy) {

    public AuditDetails() {
        this(null, null, null, null);
    }

    public record AuditUser(String email, String username, String name) {

    }

}
