package com.example.lib

fun main(){

    opgave1()

}

fun opgave1(){
    val article1: Article = Article("Jake Knapp", "Sprint")
    val article2: Article = Article("Harold Kerzner", "Kerne i projektledelse")
    val article3: Article = Article("Cole Nussbaumer Knaflic", "Storytelling with Data")
    val article4: Article = Article("Bella Martin", "Universal Methods of Design")
    val article5: Article = Article("Alla Kholmatova", "Design Systems")

    //opretter tom liste
    val articleList: MutableList<String> = mutableListOf()

    //adder article 1-5 til listen
    articleList.add(article1.toString())
    articleList.add(article2.toString())
    articleList.add(article3.toString())
    articleList.add(article4.toString())
    articleList.add(article5.toString())

    //printer listen
    println(articleList)
}
