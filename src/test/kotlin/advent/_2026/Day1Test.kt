package advent._2026

import advent.DayTest
import advent.TestInput

class Day1Test : DayTest<Day1>(::Day1) {
    override fun part1TestInput(): TestInput =
        mapOf(
            """57
                57
                55
                57
                76
                78
                57
                45
                43
                78
                43
                76
                43
                78
                57
                45
                57
                76
                43
                43
                76"""
                .trimIndent() to "186276")

    override fun part2TestInput(): TestInput =
        mapOf(
            """57
                57
                55
                57
                76
                78
                57
                45
                43
                78
                43
                76
                43
                78
                57
                45
                57
                76
                43
                43
                76"""
                .trimIndent() to "193050")
}
