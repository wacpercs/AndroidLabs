fun task6(arr: Array<Int> = arrayOf(3, 7, 2, 9, 4)) {
    // 1. Цикл for
    var prodFor = 1
    var minFor = arr[0]
    var maxFor = arr[0]
    for (x in arr) {
        prodFor *= x
        if (x < minFor) minFor = x
        if (x > maxFor) maxFor = x
    }
    println("for -> prod=$prodFor, min=$minFor, max=$maxFor")

    // 2. Цикл while
    var prodWhile = 1
    var minWhile = arr[0]
    var maxWhile = arr[0]
    var i = 0
    while (i < arr.size) {
        val x = arr[i]
        prodWhile *= x
        if (x < minWhile) minWhile = x
        if (x > maxWhile) maxWhile = x
        i++
    }
    println("while -> prod=$prodWhile, min=$minWhile, max=$maxWhile")

    // 3. Оператор forEach
    var prodEach = 1
    var minEach = arr[0]
    var maxEach = arr[0]
    arr.forEach { x ->
        prodEach *= x
        if (x < minEach) minEach = x
        if (x > maxEach) maxEach = x
    }
    println("forEach -> prod=$prodEach, min=$minEach, max=$maxEach")

    // 4. Функция reduce()
    val prodReduce = arr.reduce { acc, x -> acc * x }
    println("reduce() -> prod=$prodReduce")

    // 5. Функции min() и max()
    println("min()/max() -> min=${arr.min()}, max=${arr.max()}")
}
