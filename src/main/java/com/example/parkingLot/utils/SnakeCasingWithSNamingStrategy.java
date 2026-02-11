package com.example.parkingLot.utils;

import org.hibernate.boot.model.naming.PhysicalNamingStrategySnakeCaseImpl;
import org.hibernate.boot.model.naming.Identifier;
import org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;

public class SnakeCasingWithSNamingStrategy extends PhysicalNamingStrategySnakeCaseImpl {
    @Override
    public Identifier toPhysicalTableName(Identifier logicalName, JdbcEnvironment jdbcEnvironment) {
        String tableName = convertToSnakeCase(logicalName.getText()) + "s";
        return jdbcEnvironment.getIdentifierHelper().toIdentifier(tableName);
    }

    private String convertToSnakeCase(String string) {
        final String regex = "([a-z])([A-Z])";
        final String replacement = "$1_$2";
        final String newName = string
                .replaceAll(regex, replacement)
                .toLowerCase();
        return newName;
    }
}
