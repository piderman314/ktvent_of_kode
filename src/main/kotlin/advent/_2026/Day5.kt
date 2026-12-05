package advent._2026

import advent.Day
import java.time.LocalDate

class Day5 : Day(LocalDate.of(2026, 12, 5)) {

    companion object Part1 {
        val instructions =
            listOf<(String) -> String>(
                //                { if (it == "0") "9" else it + "9" },
                //                { (it.toInt() * 9).toString() },
                //                { (it.toInt() / 2).toString() },
                //                { it.replace('1', '9') },
                //                { "%o".format(it.toInt()) },
                //                { if (it.length == 1) "0" else it.substring(0, it.length - 1) }
                { "%o".format(it.toInt()) }, // oct
                { (it.toInt() * 5).toString() }, // *5
                { if (it.length == 1) "0" else it.substring(0, it.length - 1) }, // bksp
                { it.replace('1', '9') }, // 1 -> 9
                { if (it == "0") "6" else it + "6" }, // 6
                { (it.toInt() * 7).toString() }, // *7
                { it.replace('0', '7') }, // 0 -> 7
                { (it.toInt() / 3).toString() }, // / 3
                { if (it == "0") "1" else it + "1" } // 1
                )

        val buffer = mutableMapOf<Int, MutableSet<String>>()
    }

    override fun part1(input: String): String {
        combinations(0, "0")
        val total = mutableSetOf<String>()
        for (i in 1..3) {
            total.addAll(buffer[i]!!)
        }
        return total.sumOf { it.toInt() }.toString()
    }

    private fun combinations(level: Int, input: String) {
        println("level $level , input: $input")
        buffer.putIfAbsent(level, mutableSetOf())
        if (buffer[level]!!.contains(input)) {
            println("$level $input is in buffer")
            return
        }
        println("adding $level $input to buffer")
        buffer[level]!!.add(input)
        for (i in instructions) {
            val temp = i(input)
            if (level < 3) combinations(level + 1, temp)
        }
    }

    override fun part2(input: String): String {
        val sum = (1..9999).sum()
        println("sum $sum")
        val result = mutableSetOf<String>()
        var toTry = mutableListOf("0")
        do {
            val newToTry = mutableListOf<String>()
            for (t in toTry) {
                for (i in instructions) {
                    val r = i(t)
                    if (r.length <= 4) {
                        if (result.add(r)) {
                            newToTry.add(r)
                        }
                    }
                }
            }
            toTry = newToTry
        } while (toTry.isNotEmpty())

        return result.sumOf { it.toInt() }.toString()
    }
}
