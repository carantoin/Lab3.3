open class Programmer(
    val surname: String,
    val programsCount: Int,
    val languagesCount: Int
) {
    open fun calculateQuality(): Double {
        return (programsCount * languagesCount).toDouble()
    }

    open fun getInfo(): String {
        return "Программист: $surname\nПрограммы: $programsCount, Языки: $languagesCount\nQ: ${calculateQuality()}"
    }
}

class ProgrammerWithQuality(
    surname: String,
    programsCount: Int,
    languagesCount: Int,
    val correctPrograms: Int
) : Programmer(surname, programsCount, languagesCount) {

    override fun calculateQuality(): Double {
        val baseQ = super.calculateQuality() // Правильный вызов родительского метода
        return baseQ * correctPrograms / programsCount
    }

    override fun getInfo(): String {
        return "Программист: $surname\nПрограммы: $programsCount ($correctPrograms правильных), Языки: $languagesCount\nQp: ${"%.2f".format(calculateQuality())}"
    }
}

fun main() {
    val programmer1 = Programmer("Иванов", 10, 3)
    println(programmer1.getInfo())
    println()
    val programmer2 = ProgrammerWithQuality("Петров", 10, 3, 8)
    println(programmer2.getInfo())
    println()

    val programmer3 = ProgrammerWithQuality("Сидоров", 20, 5, 15)
    println(programmer3.getInfo())
}