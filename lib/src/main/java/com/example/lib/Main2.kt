package com.example.lib

fun main() {

    val post1 = RedditPost("Peter", "Lær om kotlin")
    val post2 = RedditPost("Johannes", "Kotlin er møj fedt til...")

    post1.upvote()
    post1.upvote()

    val posts = listOf(post1, post2)

    val sortedPosts = posts.sorted()

    println(sortedPosts)
}