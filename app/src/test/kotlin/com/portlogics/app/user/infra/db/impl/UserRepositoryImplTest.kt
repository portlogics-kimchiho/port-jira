package com.portlogics.app.user.infra.db.impl

import com.portlogics.app.config.ExposedTestConfig
import com.portlogics.app.user.domain.User
import com.portlogics.app.user.domain.UserRole
import com.portlogics.app.user.infra.db.UserRepository
import io.kotest.core.extensions.ApplyExtension
import io.kotest.core.spec.style.FunSpec
import io.kotest.extensions.spring.SpringExtension
import io.kotest.matchers.shouldBe
import io.kotest.matchers.shouldNotBe
import org.jetbrains.exposed.v1.jdbc.transactions.transaction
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
@Import(ExposedTestConfig::class, UserRepositoryImpl::class)
@Transactional
@ActiveProfiles("test")
@ApplyExtension(SpringExtension::class)
class UserRepositoryImplTest(
    @Autowired private val repo: UserRepository,
) : FunSpec({
        test("save_and_find") {
            // given
            val u =
                repo.save(
                    User(
                        id = null,
                        email = "t@t.com",
                        nickname = "tt",
                        name = "TT",
                        createdAt = null,
                        updatedAt = null,
                        roles = setOf(UserRole.ROLE_USER),
                    ),
                )

            // then
            u shouldNotBe null
            u.id shouldBe 1L

            val found = repo.findById(u.id!!)
            found?.email shouldBe "t@t.com"
        }

        test("show tables") {
            transaction {
                exec("""select table_name from information_schema.tables where table_schema='public'""") { rs ->
                    val names =
                        buildList {
                            while (rs.next()) add(rs.getString(1))
                        }
                    println("H2 tables: $names")
                }
            }
        }
    })
