
package com.bernardomg.framework.audit.jpa.model.test.configuration.model;

import com.bernardomg.framework.audit.jpa.model.AuditMetadata;

import jakarta.persistence.Embeddable;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Transient;

@Embeddable
public class UserAuditMetadata extends AuditMetadata {

    @Transient
    private static final long serialVersionUID = 1L;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by", referencedColumnName = "id", insertable = false, updatable = false)
    private AccountEntity     createdBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "updated_by", referencedColumnName = "id", insertable = false, updatable = false)
    private AccountEntity     updatedBy;

    public AccountEntity getCreatedBy() {
        return createdBy;
    }

    public AccountEntity getUpdatedBy() {
        return updatedBy;
    }

}
