// https://acmicpc.net/problem/2493
package boj.kot.p2493

import java.io.BufferedReader
import java.io.InputStreamReader


fun main() {
    val reader = BufferedReader(InputStreamReader(System.`in`))
    val n = reader.readLine().toInt()
    val heights = reader.readLine().split(" ").mapIndexed { index, string -> intArrayOf(index, string.toInt()) }
    val caught = IntArray(n)
    val stack = ArrayDeque<IntArray>(n)
    for (i in 0..<n) {
        val now = heights[i]
        while (stack.isNotEmpty() && stack.last()[1] < now[1]) {
            stack.removeLast()
        }
        if (stack.isNotEmpty()) caught[now[0]] = stack.last()[0] + 1
        stack.add(now)
    }
    println(caught.joinToString(" "))
}
