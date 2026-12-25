open class Vehicle {
    open val speed: Int = 50
    open val name: String = "Транспортное средство"

    open fun start() {
        println("$name начал движение со скоростью $speed км/ч")
    }

    open fun stop() {
        println("$name остановился")
    }
}

class Boat : Vehicle() {
    override val speed: Int = 40
    override val name: String = "Лодка"

    override fun start() {
        println("$name поплыла со скоростью $speed км/ч")
    }

    override fun stop() {
        println("$name бросила якорь")
    }
}

class Airplane : Vehicle() {
    override val speed: Int = 850
    override val name: String = "Самолет"

    override fun start() {
        println("$name взлетел со скоростью $speed км/ч")
    }

    override fun stop() {
        println("$name приземлился")
    }
}

class Tank : Vehicle() {
    override val speed: Int = 60
    override val name: String = "Танк"

    override fun start() {
        println("$name начал движение по полигону со скоростью $speed км/ч")
    }

    override fun stop() {
        println("$name прекратил движение")
    }
}

fun task10() {
    val vehicles = listOf(Vehicle(), Boat(), Airplane(), Tank())
    for (v in vehicles) {
        v.start()
        v.stop()
    }
}
