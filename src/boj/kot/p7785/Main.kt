// https://acmicpc.net/problem/7785
package boj.kot.p7785

import java.io.BufferedReader
import java.io.InputStreamReader


fun main() {
    val reader = BufferedReader(InputStreamReader(System.`in`))
    val n = reader.readLine().toInt()
    val present = mutableSetOf<String>()
    reader.useLines { lines ->
        lines.take(n)
            .forEach { log ->
                val (name, action) = log.split(" ")
                if (action == "enter") present.add(name)
                else present.remove(name)
            }
    }

    println(
        present.sortedDescending()
            .joinToString("\n")
    )
}
