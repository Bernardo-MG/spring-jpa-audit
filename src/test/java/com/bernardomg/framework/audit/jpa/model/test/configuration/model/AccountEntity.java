
package com.bernardomg.framework.audit.jpa.model.test.configuration.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity(name = "Account")
@Table(name = "audit_accounts")
public class AccountEntity {

    @Id
    @Column(name = "id")
    private Long   id;

    @Column(name = "display_name", nullable = false)
    private String name;

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

}
