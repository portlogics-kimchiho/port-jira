package com.portlogics.app.project.domain

import kotlinx.datetime.LocalDateTime

data class Project(
    val id: Long? = null,
    val key: String,
    val name: String,
    val description: String? = null,
    val createdBy: Long? = null,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime? = null,
    val deletedAt: LocalDateTime? = null,
)

fun Project.changeName(newName: String): Project = this.copy(name = newName)

fun Project.changeDescription(newDescription: String?): Project = this.copy(description = newDescription)

fun Project.markAsDeleted(deletedAt: LocalDateTime): Project = this.copy(deletedAt = deletedAt)

fun Project.restore(): Project = this.copy(deletedAt = null)
