
package com.bernardomg.framework.audit.jpa.model.test.configuration.model;

import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity(name = "AuditedRecord")
@EntityListeners(AuditingEntityListener.class)
@Table(name = "audit_records")
public class AuditedRecordEntity {

    @Embedded
    private final UserAuditMetadata audit = new UserAuditMetadata();

    @Column(name = "description", nullable = false)
    private String                  description;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long                    id;

    public UserAuditMetadata getAudit() {
        return audit;
    }

    public String getDescription() {
        return description;
    }

    public Long getId() {
        return id;
    }

    public void setDescription(final String description) {
        this.description = description;
    }

}
