fun task5(arr: Array<Int> = arrayOf(1, 5, 3, 8, 4, 9, 2)) {
    // 1. Цикл for
    print("Цикл for: ")
    for (i in 1 until arr.size - 1) {
        if (arr[i] > arr[i - 1] && arr[i] > arr[i + 1]) {
            print("${arr[i]} ")
        }
    }
    println()

    // 2. Цикл while
    print("Цикл while: ")
    var i = 1
    while (i < arr.size - 1) {
        if (arr[i] > arr[i - 1] && arr[i] > arr[i + 1]) {
            print("${arr[i]} ")
        }
        i++
    }
    println()

    // 3. Оператор forEach
    print("Оператор forEach: ")
    arr.forEachIndexed { index, value ->
        if (index in 1 until arr.size - 1 && value > arr[index - 1] && value > arr[index + 1]) {
            print("$value ")
        }
    }
    println()
}
