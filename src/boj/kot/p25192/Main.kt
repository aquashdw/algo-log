// https://acmicpc.net/problem/25192
package boj.kot.p25192

import java.io.BufferedReader
import java.io.InputStreamReader


fun main() {
    val reader = BufferedReader(InputStreamReader(System.`in`))
    val n = reader.readLine().toInt()
    val set = mutableSetOf<String>()
    var count = 0
    reader.useLines { lines ->
        lines.take(n)
            .forEach { msg ->
                if (msg == "ENTER") {
                    set.clear()
                    return@forEach
                }
                if (msg !in set) {
                    count++
                    set.add(msg)
                }
            }
    }
    println(count)
}
