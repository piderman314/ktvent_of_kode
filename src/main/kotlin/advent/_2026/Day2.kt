package advent._2026

import advent.Day
import java.time.LocalDate

class Day2 : Day {

    val waypoints = "roygbv"
    val sort = "rvbgyo"
    val distances: MutableMap<Pair<Char, Char>, Int> = mutableMapOf()
    val comparator: Comparator<Char> = Comparator.comparing { sort.indexOf(it) }

    constructor() : super(LocalDate.of(2026, 12, 2)) {
        for ((c1, element1) in waypoints.withIndex()) {
            for ((c2, element) in waypoints.withIndex()) {
                val distance = (6 + (c2 - c1)) % 6
                distances[Pair(element1, element)] = if (distance == 0) 6 else distance
            }
        }
    }

    override fun part1(input: String): String {
        var current = waypoints[0]
        var distance = 0
        for (c in input) {
            distance += distances[Pair(current, c)]!!
            current = c
        }
        return distance.toString()
    }

    override fun part2(input: String): String {
        val arr = input.toCharArray()
        val sorted = arr.sortedWith(comparator).joinToString("")
        println(sorted)
        var current = waypoints[0]
        var distance = 0
        for (c in sorted) {
            distance += distances[Pair(current, c)]!!
            current = c
        }
        return distance.toString()
    }
}
