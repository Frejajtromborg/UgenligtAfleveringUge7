package com.example.lib

/*
Write a class: RedditFrontPage

The RedditFrontPage has:

A List of all RedditPosts

A method in RedditFrontPage deletes a RedditPost from the list, by its index number
*/
class RedditFrontPage{
    // Propertie som liste
    val RedditPosts = mutableListOf<RedditPost>()

    // Method
    fun deleteARedditPost(index: Int){
        // Her fjernes et reddisposts via index
        // https://kotlinlang.org/docs/collection-write.html#removing-elements
        RedditPosts.removeAt(index)
    }
}

