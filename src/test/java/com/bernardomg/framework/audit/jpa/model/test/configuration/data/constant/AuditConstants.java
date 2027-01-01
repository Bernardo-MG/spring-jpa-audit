
package com.bernardomg.framework.audit.jpa.model.test.configuration.data.constant;

import java.time.Instant;

public final class AuditConstants {

    public static final Instant CREATED_AT          = Instant.parse("2020-02-01T00:00:00Z");

    public static final Long    CREATOR_ID          = 10L;

    public static final String  CREATOR_NAME        = "Creator";

    public static final String  DESCRIPTION         = "Description";

    public static final Instant NOW                 = Instant.parse("2026-01-01T10:00:00Z");

    public static final Long    RECORD_ID           = 100L;

    public static final String  UPDATED_DESCRIPTION = "Updated description";

    public static final Long    UPDATER_ID          = 20L;

    public static final String  UPDATER_NAME        = "Updater";

    private AuditConstants() {
        super();
    }

}
