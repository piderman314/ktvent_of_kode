package advent._2026

import advent.DayTest
import advent.TestInput

class Day2Test : DayTest<Day2>(::Day2) {
    override fun part1TestInput(): TestInput = mapOf("roygbv" to "11", "vbgyor" to "30", "vvvvvv" to "35")

    override fun part2TestInput(): TestInput =
        mapOf("vrvbvg" to "33", "groovyyoyo" to "55", "roygbvroygbvroygbv" to "103")
}
