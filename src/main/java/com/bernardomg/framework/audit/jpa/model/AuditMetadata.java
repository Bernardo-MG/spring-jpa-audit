
package com.bernardomg.framework.audit.jpa.model;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.Transient;

/**
 * Common audit columns inherited by application-specific embeddables.
 */
@MappedSuperclass
public abstract class AuditMetadata implements Serializable {

    /**
     * Serialization id.
     */
    @Transient
    private static final long serialVersionUID = 6571072545115490466L;

    @CreatedDate
    @Column(name = "created_at", updatable = false)
    private Instant           createdAt;

    @CreatedBy
    @Column(name = "created_by", updatable = false)
    private Long              createdById;

    @LastModifiedDate
    @Column(name = "updated_at")
    private Instant           updatedAt;

    @LastModifiedBy
    @Column(name = "updated_by")
    private Long              updatedById;

    public AuditMetadata() {
        super();
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj == null) || (getClass() != obj.getClass())) {
            return false;
        }
        final AuditMetadata other = (AuditMetadata) obj;
        return Objects.equals(createdAt, other.createdAt) && Objects.equals(createdById, other.createdById)
                && Objects.equals(updatedAt, other.updatedAt) && Objects.equals(updatedById, other.updatedById);
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Long getCreatedById() {
        return createdById;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public Long getUpdatedById() {
        return updatedById;
    }

    @Override
    public int hashCode() {
        return Objects.hash(createdAt, createdById, updatedAt, updatedById);
    }

    public void setCreatedAt(final Instant createdAt) {
        this.createdAt = createdAt;
    }

    public void setCreatedById(final Long createdById) {
        this.createdById = createdById;
    }

    public void setUpdatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    public void setUpdatedById(final Long updatedById) {
        this.updatedById = updatedById;
    }

    @Override
    public String toString() {
        return "AuditMetadata [createdAt=" + createdAt + ", createdById=" + createdById + ", updatedAt=" + updatedAt
                + ", updatedById=" + updatedById + "]";
    }

}
