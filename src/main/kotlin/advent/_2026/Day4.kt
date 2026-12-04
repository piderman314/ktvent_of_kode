package advent._2026

import advent.Day
import java.time.LocalDate

class Day4 : Day(LocalDate.of(2026, 12, 4)) {
    override fun part1(input: String): String {
        var count = 0
        for (line in input.lines()) {
            count += instructions(line.trim())
        }

        return count.toString()
    }

    private fun instructions(input: String): Int {
        iloop@ for (i in 1..input.length) {
            val map = "?".repeat(i).toCharArray()
            for (chunk in input.chunkedSequence(i)) {
                println("map ${map.contentToString()} chunk $chunk")
                for ((i, c) in chunk.withIndex()) {
                    if (c == '?') continue
                    if (map[i] == '?') {
                        map[i] = c
                        continue
                    }
                    if (map[i] != c) continue@iloop
                }
            }
            return i
        }
        return 0
    }

    override fun part2(input: String): String {
        return instructions(input.lines().map { it.trim() }.joinToString("")).toString()
    }
}
