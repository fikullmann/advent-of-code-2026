import java.io.File

fun main() {
    Day2.part1().let (::println)
    Day2.part2().let (::println)
}

fun inputToNumber(programInput: Char): Int = when (programInput)
    {
        'r' -> 1
        'o' -> 2
        'y' -> 3
        'g' -> 4
        'b' -> 5
        'v' -> 6
        else -> throw Exception("program had invalid input.")
    }

fun getDistance(input1: Char, input2: Char): Int {
    val number1 = inputToNumber(input1)
    val number2 = inputToNumber(input2)

    if (number1 == number2) return 6
    if (number2 > number1) {
        return number2 - number1
    } else {
        return 6 - (number1 - number2)
    }
}

object Day2 : Day<Long, Long>() {
    private val robotProgram = File("input/2").readLines()[0].toCharArray()

    override fun part1(): Long {
        var sum = 0L
        robotProgram.forEachIndexed { index, ch ->
            val distance = getDistance(if (index > 0) robotProgram[index - 1] else 'r', ch)
            sum += distance
        }
        return sum
    }

    override fun part2(): Long {
        val sortedList = robotProgram.sortedByDescending{ ch ->
            val number = inputToNumber(ch)
            if (number == 1) 7 else number
        }

        var sum = 0L
        sortedList.forEachIndexed { index, ch ->
            val distance = getDistance(if (index > 0) sortedList[index - 1] else 'r', ch)
            sum += distance
        }
        return sum
    }
}
