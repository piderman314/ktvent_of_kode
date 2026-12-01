package advent._2026

import advent.Day
import java.time.LocalDate

class Day1 : Day(LocalDate.of(2026, 12, 1)) {
    override fun part1(input: String): String {
        val grouped = input.lines().map { it.trim() }.groupBy { it }
        val sized = grouped.entries.associate { it.key to it.value.size }
        val sorted = sized.toList().sortedByDescending { it.second }.toMap()
        return sorted.map { it.key }.map { it.toInt() }.take(3).reduce { acc, i -> acc * i }.toString()
    }

    override fun part2(input: String): String {
        val grouped = input.lines().map { it.trim() }.groupBy { it }
        val sized = grouped.entries.associate { it.key to it.value.size }
        val sorted = sized.toList().sortedBy { it.second }.toMap()
        return sorted.map { it.key }.map { it.toInt() }.take(3).reduce { acc, i -> acc * i }.toString()
    }
}
