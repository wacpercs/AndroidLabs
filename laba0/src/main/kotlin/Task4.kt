fun isPrime(value: Int): Boolean {
    if (value < 2) return false
    for (d in 2 until value) {
        if (value % d == 0) return false
    }
    return true
}

fun task4(n: Int = 10) {
    var count = 0
    var candidate = 2

    while (count < n) {
        if (isPrime(candidate)) {
            count++
            println("$count-ое число: $candidate")
        }
        candidate++
    }
}
