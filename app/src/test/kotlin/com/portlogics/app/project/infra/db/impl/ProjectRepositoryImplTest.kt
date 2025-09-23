package com.portlogics.app.project.infra.db.impl

import com.portlogics.app.config.ExposedTestConfig
import com.portlogics.app.project.domain.Project
import com.portlogics.app.project.infra.db.ProjectRepository
import io.kotest.core.extensions.ApplyExtension
import io.kotest.core.spec.style.FunSpec
import io.kotest.extensions.spring.SpringExtension
import io.kotest.matchers.shouldBe
import io.kotest.matchers.shouldNotBe
import kotlinx.datetime.LocalDateTime
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.autoconfigure.ImportAutoConfiguration
import org.springframework.boot.autoconfigure.flyway.FlywayAutoConfiguration
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase
import org.springframework.boot.test.autoconfigure.jdbc.JdbcTest
import org.springframework.context.annotation.Import
import org.springframework.test.context.ActiveProfiles
import org.springframework.transaction.annotation.Transactional

@JdbcTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@ImportAutoConfiguration(FlywayAutoConfiguration::class)
@Import(ExposedTestConfig::class, ProjectRepositoryImpl::class)
@Transactional
@ActiveProfiles("test")
@ApplyExtension(SpringExtension::class)
class ProjectRepositoryImplTest(
    @Autowired private val repo: ProjectRepository,
) : FunSpec({
        test("save_and_find") {
            // given
            val u =
                repo.save(
                    Project(
                        id = null,
                        name = "test project",
                        description = "just a test project",
                        key = "TPK",
                        createdBy = null,
                        createdAt = LocalDateTime(2024, 6, 11, 0, 0, 0, 0),
                        updatedAt = null,
                    ),
                )

            // then
            u shouldNotBe null
            u.id shouldBe 1L
        }
    })
