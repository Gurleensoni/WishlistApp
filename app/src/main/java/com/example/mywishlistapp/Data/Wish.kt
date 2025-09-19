package com.example.mywishlistapp.Data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName="wish-table")
data class Wish(
    @PrimaryKey(autoGenerate = true)
    val id:Long= 0L,
    @ColumnInfo(name = "wish-title")
    val title:String="",
    @ColumnInfo(name = "wish-description")
    val description:String=""
)


object DummyWish{//creates a class and creates an instance of it in a single step
    val wishList= listOf(
      Wish(title = "Google watch 2",description= "An android watch"),
              Wish(title = "Google watch 1",description= "An android watch"),
              Wish(title = "Google watch 3",description= "An android watch"),
              Wish(title = "Google watch 4",description= "An android watch"),
    )

}
