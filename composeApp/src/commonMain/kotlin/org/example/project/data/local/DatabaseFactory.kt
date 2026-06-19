package org.example.project.data.local

import app.cash.sqldelight.db.SqlDriver
import com.example.PostDatabase
import org.example.project.domain.Post

interface DatabaseDriverFactory {
    fun createDriver(): SqlDriver
}

class LocalDatabase(
    databaseDriverFactory: DatabaseDriverFactory
) {
    private val database = PostDatabase(
        databaseDriverFactory.createDriver()
    )
    private val query = database.postDatabaseQueries

    fun readAllPosts(): List<Post> {
        println("INFO: Reading the cached data from the local database...")
        return query.readAllPosts()
            .executeAsList()
            .map {
                Post(
                    userId = it.userId.toInt(),
                    id = it.id.toInt(),
                    title = it.title,
                    body = it.body
                )
            }
    }

    fun insertAllPosts(posts: List<Post>) {
        println("INFO: Caching the data from the network...")
        query.transaction {
            posts.forEach { post ->
                query.insertPost(
                    userId = post.userId.toLong(),
                    id = post.id.toLong(),
                    title = post.title,
                    body = post.body
                )
            }
        }
    }

    fun removeAllPosts() {
        query.removeAllPosts()
    }
}