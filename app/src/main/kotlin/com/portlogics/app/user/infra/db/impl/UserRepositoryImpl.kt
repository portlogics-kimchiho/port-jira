package com.portlogics.app.user.infra.db.impl

import com.portlogics.app.user.domain.User
import com.portlogics.app.user.infra.db.UserRepository
import com.portlogics.app.user.infra.db.UserRolesTable
import com.portlogics.app.user.infra.db.UsersTable
import com.portlogics.app.user.infra.db.toUser
import org.apache.catalina.realm.UserDatabaseRealm.getRoles
import org.jetbrains.exposed.v1.core.SqlExpressionBuilder.eq
import org.jetbrains.exposed.v1.core.innerJoin
import org.jetbrains.exposed.v1.jdbc.insert
import org.jetbrains.exposed.v1.jdbc.insertAndGetId
import org.jetbrains.exposed.v1.jdbc.select
import org.jetbrains.exposed.v1.jdbc.selectAll
import org.springframework.stereotype.Repository
import org.springframework.transaction.annotation.Transactional
import java.nio.file.Files.copy

@Repository
class UserRepositoryImpl : UserRepository {
    override fun save(user: User): User {
        val newUserId: Long =
            UsersTable
                .insertAndGetId {
                    it[nickname] = user.nickname
                    it[email] = user.email
                    it[name] = user.name
                }.value

        user.roles.forEach { roleValue ->
            UserRolesTable.insert {
                it[userId] = newUserId
                it[role] = roleValue
            }
        }

        return user.copy(id = newUserId)
    }

    override fun findById(id: Long): User? {
        val rows =
            UsersTable
                .innerJoin(UserRolesTable, { UsersTable.id }, { UserRolesTable.userId })
                .selectAll()
                .where(UsersTable.id.eq(id))
                .toList()
        if (rows.isEmpty()) return null
        val roles = rows.map { it[UserRolesTable.role].toString() }.toSet()
        return rows.first().toUser(roles)
    }

    override fun findByEmail(email: String): User? {
        val rows =
            UsersTable
                .innerJoin(UserRolesTable, { UsersTable.id }, { UserRolesTable.userId })
                .selectAll()
                .where(UsersTable.email.eq(email))
                .toList()
        if (rows.isEmpty()) return null
        val roles = rows.map { it[UserRolesTable.role].toString() }.toSet()
        return rows.first().toUser(roles)
    }

    override fun existsByNickname(nickname: String): Boolean =
        UsersTable.select(UsersTable.id).where(UsersTable.nickname.eq(nickname)).count() > 0
}
