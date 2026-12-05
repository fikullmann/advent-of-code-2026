import java.io.File

fun main() {
    //Day2.part1().let (::println)
    Day2.part2().let (::println)
    Day2.part2Alternative().let (::println)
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

    return if (number2 > number1) {
        number2 - number1
    } else {
        6 - (number1 - number2)
    }
}

object Day2 : Day<Long, Long>() {
    private val robotProgram = File("input/2").readLines()[0].toCharArray()

    override fun part1(): Long {
        return robotProgram.foldIndexed(0L) { index, acc, ch ->
            val distance = getDistance(if (index > 0) robotProgram[index - 1] else 'r', ch)
            acc + distance
        }
    }

    override fun part2(): Long {
        val sortedList = robotProgram.sortedByDescending{ ch ->
            val number = inputToNumber(ch)
            if (number == 1) 7 else number
        }

        return sortedList.foldIndexed(0L) { index, acc, ch ->
            val distance = getDistance(if (index > 0) sortedList[index - 1] else 'r', ch)
            acc + distance
        }
    }

    fun part2Alternative(): Long {
        val length = robotProgram.size
        var distinctOrderedList = robotProgram.distinct().sortedByDescending{ ch ->
            val number = inputToNumber(ch)
            if (number == 1) 7 else number
        }

        val sumDifferent = distinctOrderedList.foldIndexed(0L) { index, acc, ch ->
            val distance = getDistance(if (index > 0) distinctOrderedList[index - 1] else 'r', ch)
            acc + distance
        }
        val sumSame = (length - distinctOrderedList.size) * 6

        return sumDifferent + sumSame
    }
}
