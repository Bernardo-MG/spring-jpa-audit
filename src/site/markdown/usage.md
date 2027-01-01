## Usage

Implement `AuditablePrincipal` on the application's existing authenticated
principal, returning its persistent user identifier from `getId()`.

Define the concrete audit embeddable in the consuming application's JPA model.
For example, the security starter can use its existing `AuditUserEntity`:

```java
@Embeddable
public class UserAuditMetadata extends AuditMetadata {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by", referencedColumnName = "id",
        insertable = false, updatable = false)
    private AuditUserEntity createdBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "updated_by", referencedColumnName = "id",
        insertable = false, updatable = false)
    private AuditUserEntity updatedBy;

    // Getters and setters

}
```

`AuditMetadata` is an abstract `@MappedSuperclass` containing the four audit
fields. A consuming application without author relationships can define a
concrete embeddable extending it without additional fields.

Enable auditing on entities using the standard Spring Data listener:

```java
@EntityListeners(AuditingEntityListener.class)
public class ExampleEntity {

    @Embedded
    private UserAuditMetadata audit = new UserAuditMetadata();

    // Existing entity fields and methods

}
```

The same four columns and flat property paths are retained. The mapped
superclass does not introduce a discriminator column or a nested embeddable.

Map the application-specific author entities to `AuditDetails.AuditUser` within
the normal persistence transaction, then use the library mapper:

```java
AuditMetadataMapper.toDomain(audit, createdBy, updatedBy);
```

Here `createdBy` and `updatedBy` are already mapped domain audit users (or null).
The library mapper accepts those values rather than resolving users itself.
It returns empty audit details for null metadata. The application-specific
author associations are fetched through JPA as before.

The consuming application enables JPA auditing and registers its auditor. For
example, in the existing Spring configuration:

```java
@EnableJpaAuditing(auditorAwareRef = "auditorAware", modifyOnCreate = false)
@Configuration
public class AuditConfiguration {

    @Bean("auditorAware")
    public AuditorAware<Long> getAuditorAware() {
        return new SpringSecurityAuditorAware(new AuthenticationTrustResolverImpl());
    }

}
```

The supplied auditor accepts authenticated `UsernamePasswordAuthenticationToken` instances whose
principal implements `AuditablePrincipal`. No auditor is returned for unsupported
authentication or principal types, missing authentication or missing IDs.

Creation fills the creation fields only (`modifyOnCreate = false`); updates fill
the modification fields through standard Spring Data auditing. Audit author
associations are read-only; Spring Data writes the associated ID fields.

The library does not register any configuration or beans automatically. Scan
the application's concrete audit embeddable and its author entity through the
normal application JPA mappings.

### Migrating from the security starter

Retain the starter's `AuditUserEntity` and its table mapping. Move the four audit
fields into the library base class by extending `AuditMetadata` in the starter's
existing audit embeddable, retaining its two read-only author associations.
The concrete embeddable can keep its existing name using the fully qualified
superclass name if necessary. Keep the existing auditing configuration and
register `SpringSecurityAuditorAware`. Implement `AuditablePrincipal` on the
existing security principal. Adapt the existing mapper to pass domain authors
to the library mapper.

The existing database and entity listener configuration remain unchanged. No
schema migration is required when the original column names are preserved.

## Packages

| Package | Contents |
| --- | --- |
| `com.bernardomg.audit.domain.model` | `AuditDetails` and its nested `AuditUser` |
| `com.bernardomg.audit.jpa.model` | `AuditMetadata`, `AuditMetadataMapper` |
| `com.bernardomg.audit.springframework` | `AuditablePrincipal`, `SpringSecurityAuditorAware` |
