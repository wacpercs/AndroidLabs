package com.example.mycity.data

import com.example.mycity.R
import com.example.mycity.model.CategoryType
import com.example.mycity.model.Place

object MyCityDataProvider {
    val allPlaces = listOf(
        // Рестораны
        Place(1, CategoryType.Restaurants, "СибирьСибирь", "ул. Ленина, 21", "Современная сибирская кухня и уютный интерьер в центре города.", R.drawable.place_restaurant),
        Place(2, CategoryType.Restaurants, "Жерарня", "ул. Ленина, 11", "Авторский ресторан с сезонными блюдами и тёплой атмосферой.", R.drawable.place_restaurant),
        Place(3, CategoryType.Restaurants, "Beerman & Grill", "Вокзальная маг., 1", "Стейки, гриль-меню и просторный зал для встреч с друзьями.", R.drawable.place_restaurant),

        // Парки
        Place(4, CategoryType.Parks, "Михайловская набережная", "ул. Большевистская, 12Б", "Прогулочная зона вдоль Оби с велодорожками и видом на закат.", R.drawable.place_park),
        Place(5, CategoryType.Parks, "Центральный парк", "ул. Мичурина, 8", "Зелёный парк в самом сердце города с аллеями и летней сценой.", R.drawable.place_park),
        Place(6, CategoryType.Parks, "Заельцовский парк", "Парковая ул., 88", "Большой сосновый бор для прогулок, пикников и спорта на свежем воздухе.", R.drawable.place_park),

        // Кофейни
        Place(7, CategoryType.Cafes, "Skuratov Coffee", "Красный проспект, 22", "Спешелти-кофейня с авторским рафом и нитро-кофе.", R.drawable.place_cafe),
        Place(8, CategoryType.Cafes, "Академия Кофе", "ул. Ленина, 3", "Светлая кофейня с собственной обжаркой зерна и свежей выпечкой.", R.drawable.place_cafe),
        Place(9, CategoryType.Cafes, "Чашка Кофе", "Красный проспект, 28", "Классическая городская кофейня для завтраков и спокойной работы.", R.drawable.place_cafe),

        // Кинотеатры
        Place(10, CategoryType.Cinemas, "Победа", "ул. Ленина, 7", "Исторический кинотеатр с фестивальными показами и уютными залами.", R.drawable.place_cinema),
        Place(11, CategoryType.Cinemas, "Синема Парк", "ул. Военная, 5", "Мультиплекс с большими экранами и удобными креслами.", R.drawable.place_cinema),
        Place(12, CategoryType.Cinemas, "Каро 10 Галерея", "ул. Гоголя, 13", "Современный кинотеатр с качественным звуком и новинками проката.", R.drawable.place_cinema),

        // Торговые центры
        Place(13, CategoryType.Malls, "Аура", "ул. Военная, 5", "Крупный торгово-развлекательный центр с магазинами и фудкортом.", R.drawable.place_mall),
        Place(14, CategoryType.Malls, "Галерея Новосибирск", "ул. Гоголя, 13", "Удобный ТРЦ в центре города рядом с метро.", R.drawable.place_mall),
        Place(15, CategoryType.Malls, "Сибирский Молл", "ул. Фрунзе, 238", "Семейный торговый центр с гипермаркетом, кафе и развлечениями.", R.drawable.place_mall)
    )

    fun placesForCategory(category: CategoryType): List<Place> =
        allPlaces.filter { it.category == category }
}
