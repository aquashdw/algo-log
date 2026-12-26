// https://acmicpc.net/problem/24511
package boj.kot.p24511

import java.io.BufferedReader
import java.io.InputStreamReader


fun main() {
    val reader = BufferedReader(InputStreamReader(System.`in`))
    val n = reader.readLine().toInt()
    val dss = reader.readLine().split(" ").map { it.toInt() }
    val items = reader.readLine().split(" ").map { it.toInt() }
    val queue = ArrayDeque<Int>(n)
    (0..<n).filter { dss[it] != 1 }
        .map { items[it] }
        .reversed()
        .forEach { queue.add(it) }

    val m = reader.readLine().toInt()
    println(reader.readLine().split(" ").map { it.toInt() }
        .map {
            queue.add(it)
            queue.removeFirst()
        }.joinToString(" "))
}
