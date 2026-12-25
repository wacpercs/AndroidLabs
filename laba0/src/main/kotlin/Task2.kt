fun task2() {
    var count = 0
    var sum = 0

    println("Вводите числа (0 для завершения):")
    while (true) {
        val number = readln().trim().toInt()
        if (number == 0) break
        sum += number
        count++
    }

    val average = if (count > 0) sum.toDouble() / count else 0.0
    println("Количество: $count")
    println("Сумма: $sum")
    println("Среднее арифметическое: $average")
}
