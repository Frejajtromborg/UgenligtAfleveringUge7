package com.example.lib

fun main(){

        val frontPage = RedditFrontPage()

        val post1 = RedditPost("Min underviser sagde 'det er simpelt' – det var det ikke", "OOP_Overlever") // navne ideer fra chat:)
        val post2 = RedditPost("MutableList eller listOf? Eksistentiel krise", "GenericGuru") // navne ideer fra chat:)
        val post3 = RedditPost("Hvordan forklarer man Comparable til sin kat?", "NullPointerNinja")
        val post4 = RedditPost("Jeg debugged i 2 timer… det var en stavefejl", "SyntaxSurvivor")

        frontPage.RedditPosts.add(post1)
        frontPage.RedditPosts.add(post2)
        frontPage.RedditPosts.add(post3)
        frontPage.RedditPosts.add(post4)

        println(frontPage.RedditPosts)
        println("Now we can try and remove a post")

        frontPage.deleteARedditPost(3)

        println(frontPage.RedditPosts)
}