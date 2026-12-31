// https://acmicpc.net/problem/27160
package boj.kot.p27160

import java.io.BufferedReader
import java.io.InputStreamReader


fun main() {
    val reader = BufferedReader(InputStreamReader(System.`in`))
    val n = reader.readLine().toInt()
    val fruitCount = mutableMapOf<String, Int>()
    (0..<n).forEach { _ ->
        val tokens = reader.readLine().split(" ")
        val fruit = tokens[0]
        val count = tokens[1].toInt()

        fruitCount[fruit] = (fruitCount[fruit] ?: 0) + count
    }
    println(if (fruitCount.values.any { count -> count == 5 }) "YES" else "NO")
}
