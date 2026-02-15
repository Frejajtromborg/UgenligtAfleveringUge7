package com.example.lib

fun main(){
    val inventory = Inventory()
    inventory.addProducts("Banana", 14)
    inventory.addProducts("Apple", 8)

    inventory.displayInventory()


    println("Now if we want to remove Banana")
    inventory.removeProducts("Banana", 14)

    inventory.displayInventory()
    //Jeg kan ikke få den til kun at remove banana?
}