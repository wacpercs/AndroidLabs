class NumberArrayHelper(private val numbers: IntArray) {

    fun sumOfPositive(): Int {
        var sum = 0
        for (n in numbers) {
            if (n > 0) sum += n
        }
        return sum
    }

    fun product(): Int {
        var prod = 1
        for (n in numbers) {
            prod *= n
        }
        return prod
    }

    fun average(): Double {
        if (numbers.isEmpty()) return 0.0
        return numbers.sum().toDouble() / numbers.size
    }
}

fun task8() {
    val helper = NumberArrayHelper(intArrayOf(-2, 4, 5, -1, 3))
    println("Сумма положительных: ${helper.sumOfPositive()}")
    println("Произведение элементов: ${helper.product()}")
    println("Среднее арифметическое: ${helper.average()}")
}
