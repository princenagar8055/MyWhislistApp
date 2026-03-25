package com.example.mywhislistapp.data

data class Wish(
    val id: Long = 0L,
    val title: String ="",
    val description: String = ""
)

object DummyWish{
    val wishList = listOf(
        Wish(title = "Lamborghini",
            description = " the all new models of the lambo. aventador"),
        Wish(title = "Audi",
            description = "all the lastly produced variants of the Audi R8 V10+"),
        Wish(title = "LandRover",
            description = "The all new range rover evoque dark blue"),
        Wish(title = "Ford",
            description = "ford mustang 427 boss ")

    )
}