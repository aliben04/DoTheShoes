package com.example.clothes.classes


class Shoes {
    var id = 0
    var name: String = ""
    var brand: String = ""
    var size: Double = 0.0
    var availableColors: Int = 0
    var price: Double = 0.0
    var photo: Int = 0
    var material: String = ""
    var description: String = ""
    var category: String = ""
    var inStock: Boolean = true
    var rating: Float = 0f

    constructor()

    constructor(
        name: String,
        brand: String,
        size: Double,
        availableColors: Int,
        price: Double,
        photo: Int,
        material: String,
        description: String,
        category: String,
        inStock: Boolean = true,
        rating: Float = 0f
    ) {
        id = ++comp
        this.name = name
        this.brand = brand
        this.size = size
        this.availableColors = availableColors
        this.price = price
        this.photo = photo
        this.material = material
        this.description = description
        this.category = category
        this.inStock = inStock
        this.rating = rating
    }

    override fun toString(): String {
        return "Shoes(id=$id, name='$name', brand='$brand', size=$size, " +
                "availableColors=$availableColors, price=$${"%.2f".format(price)}, " +
                "photo=$photo, material='$material', category='$category', " +
                "inStock=$inStock, rating=$rating)"
    }

    companion object {
        private var comp = 0
    }
}