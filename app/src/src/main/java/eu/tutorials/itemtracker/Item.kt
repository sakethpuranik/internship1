package eu.tutorials.itemtracker

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "items")
data class Item(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val quantity: Int,
    val rating: Int,
    val remarks: String,
    val images: List<String> // Storing URIs of images
)