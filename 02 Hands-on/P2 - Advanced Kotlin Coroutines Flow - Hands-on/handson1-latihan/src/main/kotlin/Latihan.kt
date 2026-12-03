import kotlinx.coroutines.*

suspend fun fetchUserProfile(userId: String): String {
    delay(1000)
    return "User: John Doe"
}

suspend fun fetchUserPosts(userId: String): List<String> {
    delay(800)
    return listOf("Post 1", "Post 2", "Post 3")
}

fun main() = runBlocking {
    val startTime = System.currentTimeMillis()

    val profileDeferred = async {
        fetchUserProfile("123")
    }

    val postsDeferred = async {
        fetchUserPosts("123")
    }

    val profile = profileDeferred.await()
    val posts = postsDeferred.await()

    println(profile)
    println("Posts:")
    posts.forEach {
        println(it)
    }

    val endTime = System.currentTimeMillis()
    println("Waktu: ${endTime - startTime}ms")
}