package com.example.mvidemocompose.itemlist

class FakePostRepository : PostRepository {
    override suspend fun getPosts(): List<Post> {
        return listOf(
            Post(id = 1, title = "First", body = "Hello"),
            Post(id = 2, title = "Second", body = "World")
        )
    }
}
