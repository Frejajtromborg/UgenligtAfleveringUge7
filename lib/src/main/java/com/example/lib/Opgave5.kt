package com.example.lib

/*
Create a product inventory system where each product has a name and a quantity.
Implement functions to add products, remove products, and display the current inventory.
*/
class Product (var name: String, var quantity: Int){


}
class Inventory(){
    val products = mutableListOf<Product>()

    fun addProducts(name: String, quantity: Int){
    products.add(Product(name, quantity))
    }
    // https://kotlinlang.org/docs/collection-write.html#adding-elements


    fun removeProducts(name: String, quantity: Int){
        products.remove(Product(name, quantity))
    }
    // https://kotlinlang.org/docs/collection-write.html#removing-elements

    fun displayInventory(){
        products.forEach { product -> println(product.name + product.quantity) }
    }
}