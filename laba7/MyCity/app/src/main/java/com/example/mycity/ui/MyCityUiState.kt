package com.example.mycity.ui

import com.example.mycity.data.MyCityDataProvider
import com.example.mycity.model.CategoryType
import com.example.mycity.model.Place

data class MyCityUiState(
    val currentCategory: CategoryType = CategoryType.Restaurants,
    val places: List<Place> = MyCityDataProvider.placesForCategory(CategoryType.Restaurants),
    val selectedPlace: Place = MyCityDataProvider.placesForCategory(CategoryType.Restaurants).first()
)
