package com.example.sample

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.RestController

data class AdminId(
    val id: String,
)

data class Author(
    val kind: Kind,
    val id: String?,
    val managerId: AdminId?,
) {
    enum class Kind {
        SYSTEM,
        NORMAL,
        PREMIUM,
        ADMIN,
    }

    companion object {
        fun normal(id: String) = Author(Author.Kind.NORMAL, id = id, managerId = null)

        fun premium(id: String) = Author(Author.Kind.PREMIUM, id = id, managerId = null)

        fun admin(managerId: AdminId) = Author(Author.Kind.ADMIN, managerId = managerId, id = null)

        fun system() = Author(Author.Kind.SYSTEM, null, null)
    }
}

@RestController
class FooController : FooApi {
    fun irrelevant(authorDTO: AuthorDTO?): ResponseEntity<String?> {
        val author = toDomainEventAuthor(authorDTO)
        return ResponseEntity.ok(author?.id)
    }

    private fun toDomainEventAuthor(author: AuthorDTO?): Author? =
        author?.let {
            when (it) {
                is NormalAuthorDTO -> Author.normal(it.id)
                is AdminAuthorDTO -> Author.admin(AdminId(it.id))
                is SystemAuthorDTO -> Author.system()
            }
        }
}
