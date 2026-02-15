package com.example.lib
import java.time.LocalDate
import kotlin.dec
import kotlin.inc

/*
Write a class: RedditPost
A Redditpost has :
A date of which is has been posted
An author
A balance of upvotes / downvotes
A Title
When a new instance of RedditPost is instantiated:
The current date will be generated.
The balance of upvotes and downvotes starts at 1.
The title and author has to be provided by the constructor.
Ensure all attributes are private, but accesible by getters & setters.
Implement functionality such that redditposts can be sorted by upvotes/downvotes
*/


class RedditPost(
    private var author: String,
    private var title: String
) : Comparable<RedditPost> { // Hjælp fra chat til Comparable = At implementere Comparable betyder: Klassen ved selv hvordan den skal sammenlignes med en anden af samme type.

    private val date: LocalDate = LocalDate.now() // LocalDate.now() genererer dato automatisk
    private var balance: Int = 1

    // Getters
    fun getAuthor(): String = author
    fun getTitle(): String = title
    fun getDate(): LocalDate = date
    fun getBalance(): Int = balance

    // Setters
    fun setAuthor(newAuthor: String) {
        author = newAuthor
    }

    fun setTitle(newTitle: String) {
        title = newTitle
    }

    // Voting
    fun upvote() {
        balance++
    }

    fun downvote() {
        balance--
    }

    // Sorting by balance - compareTo definerer hvordan to objekter sammenlignes
    override fun compareTo(other: RedditPost): Int { // compareTo bruges til sortering. Fik jeg fra chat at jeg skulle bruge, istedet for som jeg plejer, to string.
        return this.balance - other.balance
    }

    override fun toString(): String {
        return "RedditPost(author='$author', title='$title', date=$date, balance=$balance)"
    }
}
