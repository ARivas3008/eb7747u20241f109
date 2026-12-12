package com.bulkflow.supply.platform.eb7747u20241f109.shared.infrastructure.persistence.jpa.configuration.strategy;

import org.hibernate.boot.model.naming.Identifier;
import org.hibernate.boot.model.naming.PhysicalNamingStrategy;
import org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import static io.github.encryptorcode.pluralize.Pluralize.pluralize;

public class SnakeCaseWithPluralizedTablePhysicalNamingStrategy implements PhysicalNamingStrategy {
    public Identifier toPhysicalCatalogName(Identifier identifier, JdbcEnvironment environment) { return identifier; }
    public Identifier toPhysicalSchemaName(Identifier identifier, JdbcEnvironment environment) { return snakeCase(identifier); }
    public Identifier toPhysicalTableName(Identifier identifier, JdbcEnvironment environment) { return identifier == null ? null : snakeCase(Identifier.toIdentifier(pluralize(identifier.getText()), identifier.isQuoted())); }
    public Identifier toPhysicalSequenceName(Identifier identifier, JdbcEnvironment environment) { return snakeCase(identifier); }
    public Identifier toPhysicalColumnName(Identifier identifier, JdbcEnvironment environment) { return snakeCase(identifier); }
    private Identifier snakeCase(Identifier identifier) {
        if (identifier == null) return null;
        return Identifier.toIdentifier(identifier.getText().replaceAll("([a-z])([A-Z])", "$1_$2").toLowerCase(java.util.Locale.ROOT), identifier.isQuoted());
    }
}