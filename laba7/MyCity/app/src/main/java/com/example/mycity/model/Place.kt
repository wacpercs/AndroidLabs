package com.example.mycity.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.example.mycity.R

enum class CategoryType(@StringRes val titleRes: Int) {
    Restaurants(R.string.category_restaurants),
    Parks(R.string.category_parks),
    Cafes(R.string.category_cafes),
    Cinemas(R.string.category_cinemas),
    Malls(R.string.category_malls)
}

data class Place(
    val id: Int,
    val category: CategoryType,
    val name: String,
    val address: String,
    val description: String,
    @DrawableRes val imageRes: Int
)
