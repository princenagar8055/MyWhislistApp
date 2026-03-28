package com.example.mywhislistapp.data
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "wish-table")
data class Wish(

    @PrimaryKey(autoGenerate = true)       // this will automatically add the number by +1 here apply at the id number.
    val id: Long = 0L,
   @ColumnInfo(name = "wish-title")
    val title: String ="",
    @ColumnInfo(name ="wish-desc")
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

//workflow 1.
// three columns id title description
// hold the main content