fun task3() {
    val secret = (0..10).random()
    println("Угадайте число от 0 до 10:")

    while (true) {
        val guess = readln().trim().toInt()
        when {
            guess > secret -> println("Много")
            guess < secret -> println("Мало")
            else -> {
                println("Угадал")
                break
            }
        }
    }
}
