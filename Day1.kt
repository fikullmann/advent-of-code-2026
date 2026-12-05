import java.io.File

fun main() {
    Day1.part1().let (::println)
    Day1.part2().let (::println)
}

object Day1 : Day<Int, Int>() {
    private val lineStrings = File("input/1").readLines()

    var sortedIds = lineStrings.distinct().map { it.toInt() to (lineStrings.count { id ->
        it == id
    })
    }.sortedByDescending {
        it.second
    }

    override fun part1(): Int {
        println(sortedIds[0].first)
        println(sortedIds[1].first)
        println(sortedIds[2].first)
        return sortedIds[0].first * sortedIds[1].first * sortedIds[2].first
    }

    override fun part2(): Int {
        val size = sortedIds.size
        println(sortedIds[size -1].first)
        println(sortedIds[size-2].first)
        println(sortedIds[size-3].first)
        return sortedIds[size- 1].first * sortedIds[size-2].first * sortedIds[size-3].first
    }
}
