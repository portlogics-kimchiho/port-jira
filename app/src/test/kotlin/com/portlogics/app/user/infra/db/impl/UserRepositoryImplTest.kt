package com.portlogics.app.user.infra.db.impl

import com.portlogics.app.user.domain.User
import com.portlogics.app.user.domain.UserRole
import com.portlogics.app.user.infra.db.UserRepository
import io.kotest.core.extensions.ApplyExtension
import io.kotest.core.spec.style.FunSpec
import io.kotest.extensions.spring.SpringExtension
import io.kotest.matchers.shouldBe
import io.kotest.matchers.shouldNotBe
import org.junit.jupiter.api.TestInstance
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.context.ActiveProfiles
import org.springframework.transaction.annotation.Transactional

@Transactional
@ActiveProfiles("test")
@SpringBootTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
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
    })
