package com.example.lunchtray.datasource

import com.example.lunchtray.model.MenuItem.AccompanimentItem
import com.example.lunchtray.model.MenuItem.EntreeItem
import com.example.lunchtray.model.MenuItem.SideDishItem

object DataSource {
    val entreeMenuItems = listOf(
        EntreeItem("Cauliflower", "Whole cauliflower, brined, roasted, and deep fried", 7.00),
        EntreeItem("Three Bean Chili", "Black beans, red beans, kidney beans, slow cooked", 4.00),
        EntreeItem("Mushroom Pasta", "Penne pasta, mushrooms, basil, with plum tomatoes", 5.50),
        EntreeItem("Spicy Black Bean Skillet", "Seasonal vegetables, black beans, house spice blend", 5.50)
    )

    val sideDishMenuItems = listOf(
        SideDishItem("Summer Salad", "Heirloom tomatoes, butter lettuce, peaches, avocado", 2.50),
        SideDishItem("Butternut Squash Soup", "Roasted butternut squash, roasted peppers, chili oil", 3.00),
        SideDishItem("Spicy Potatoes", "Marble potatoes, roasted, and fried in house spice blend", 2.00)
    )

    val accompanimentMenuItems = listOf(
        AccompanimentItem("Lunch Roll", "Fresh baked roll made in house", 0.50),
        AccompanimentItem("Mixed Berries", "Strawberries, blueberries, raspberries, and huckleberries", 1.00),
        AccompanimentItem("Pickled Veggies", "Pickled cucumbers and carrots, made in house", 0.50)
    )
}
