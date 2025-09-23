package com.portlogics.app.config

import org.jetbrains.exposed.v1.jdbc.Database
import org.jetbrains.exposed.v1.spring.transaction.SpringTransactionManager
import org.springframework.boot.autoconfigure.flyway.FlywayMigrationStrategy
import org.springframework.boot.test.context.TestConfiguration
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.DependsOn
import javax.sql.DataSource

@TestConfiguration
class ExposedTestConfig(
    private val ds: DataSource,
) {
    @Bean
    fun flywayMigrationStrategy(): FlywayMigrationStrategy =
        FlywayMigrationStrategy { flyway ->
            flyway.migrate()
        }

    @Bean
    @DependsOn("flyway") // ✅ Flyway 이후에 Exposed 연결
    fun exposedDatabase(): Database = Database.connect(ds) // 단 한 번만 연결

    @Bean
    fun springTxManager() = SpringTransactionManager(ds)
}
