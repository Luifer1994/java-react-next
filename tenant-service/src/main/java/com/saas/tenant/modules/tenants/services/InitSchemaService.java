package com.saas.tenant.modules.tenants.services;

import liquibase.Liquibase;
import liquibase.database.Database;
import liquibase.database.DatabaseFactory;
import liquibase.database.jvm.JdbcConnection;
import liquibase.resource.ClassLoaderResourceAccessor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.Statement;

@Service
@RequiredArgsConstructor
public class InitSchemaService {

    private final DataSource dataSource;

    public void execute(String schema) {
        try (Connection connection = dataSource.getConnection()) {
            // 1. Create Schema
            try (Statement statement = connection.createStatement()) {
                statement.execute("CREATE SCHEMA IF NOT EXISTS " + schema);
            }

            // 2. Run Liquibase on the new schema
            Database database = DatabaseFactory.getInstance().findCorrectDatabaseImplementation(new JdbcConnection(connection));
            database.setDefaultSchemaName(schema);
            database.setLiquibaseSchemaName(schema);

            Liquibase liquibase = new Liquibase("db/changelog/tenant-master.yaml", new ClassLoaderResourceAccessor(), database);
            liquibase.update("");

        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize schema: " + schema, e);
        }
    }

    public void deleteSchema(String schema) {
        try (Connection connection = dataSource.getConnection()) {
            try (Statement statement = connection.createStatement()) {
                statement.execute("DROP SCHEMA IF EXISTS " + schema + " CASCADE");
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to delete schema: " + schema, e);
        }
    }
}
