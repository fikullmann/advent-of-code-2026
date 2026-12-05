import java.io.File
import kotlin.math.max

fun main() {
    Day3.part1().let (::println)
    Day3.part2().let (::println)
}

object Day3 : Day<Int, Long>() {
    private val forest = File("input/3").readLines().map { it.toCharArray() }
    private val forestMap: Set<Location> = buildSet {
        forest.forEachIndexed { colIdx, chars ->
            chars.forEachIndexed { rowIdx, ch ->
                if (ch == '#') this.add(Location(rowIdx, colIdx))
            }
        }
    }

    override fun part1(): Int {
        return forestMap.sumOf { location ->
            checkSquareFor(location)
        }
    }

    fun checkSquareFor(location: Location): Int
    {
        var sum = 0
        for (i in 1 until (forest.size - max(location.col, location.row)))
        {
            if (!forestMap.contains(Location(location.row + i, location.col))) continue
            if (!forestMap.contains(Location(location.row, location.col + i))) continue
            if (!forestMap.contains(Location(location.row + i, location.col + i))) continue
            sum++
        }
        return sum
    }

    fun checkSquareWithRotationFor(location: Location): Long
    {
        var sum = 0L
        for (i in 1 until forest.size) {
            for (rotation in 0 until i) {
                if (!forestMap.contains(Location(location.row + i - rotation, location.col + rotation))) continue
                if (!forestMap.contains(Location(location.row - rotation, location.col + i -rotation))) continue
                if (!forestMap.contains(Location(location.row + i - rotation *2, location.col + i))) continue
                sum++
            }
        }
        return sum
    }

    override fun part2(): Long {
        return forestMap.sumOf { location ->
            checkSquareWithRotationFor(location)
        }
    }

}
