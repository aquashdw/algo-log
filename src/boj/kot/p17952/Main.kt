// https://acmicpc.net/problem/17952
package boj.kot.p17952

import java.io.BufferedReader
import java.io.InputStreamReader


fun main() {
    val reader = BufferedReader(InputStreamReader(System.`in`))
    val n = reader.readLine().toInt()
    val stack = ArrayDeque<IntArray>()
    var total = 0
    reader.useLines { lines ->
        lines.take(n)
            .forEach { line ->
                val assignment = line.split(" ").stream()
                    .mapToInt { it.toInt() }
                    .toArray()

                if (assignment[0] == 1) {
                    stack.addLast(assignment)
                }

                if (stack.isNotEmpty()) {
                    val assignment = stack.removeLast()
                    assignment[2]--
                    if (assignment[2] == 0) total += assignment[1]
                    else stack.addLast(assignment)
                }
            }
    }
    println(total)
}
