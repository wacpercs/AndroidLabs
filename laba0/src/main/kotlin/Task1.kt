fun task1() {
    print("Введите целое положительное число: ")
    val input = readln().trim()

    // Способ 1: через целочисленное деление и остаток от деления
    var number = input.toInt()
    val lastDigit = number % 10
    while (number >= 10) {
        number /= 10
    }
    val firstDigit = number
    println("Сумма первой и последней цифры (через % и /): ${firstDigit + lastDigit}")

    // Способ 2: через first() и last()
    val sumChars = input.first().digitToInt() + input.last().digitToInt()
    println("Сумма первой и последней цифры (через first/last): $sumChars")
}
