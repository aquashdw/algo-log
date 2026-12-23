// https://acmicpc.net/problem/1717
package boj.kot.p1717

import java.io.BufferedReader
import java.io.InputStreamReader


fun main() {
    val reader = BufferedReader(InputStreamReader(System.`in`))
    val (n, m) = (reader.readLine() ?: throw IllegalArgumentException()).split(" ")
        .map { it.toInt() }

    val parents = IntArray(n + 1) { it }
    fun findSet(x: Int): Int {
        if (parents[x] == x) return x
        parents[x] = findSet(parents[x])
        return parents[x]
    }

    fun union(x: Int, y: Int) {
        parents[findSet(y)] = parents[findSet(x)]
    }

    val answer = StringBuilder()
    reader.useLines { lines ->
        lines.take(m)
            .forEach { line ->
                val (cmd, x, y) = line.split(" ").map { it.toInt() }
                if (cmd == 0) union(x, y)
                else answer.append(if (findSet(x) == findSet(y)) "YES" else "NO")
                    .append('\n')
            }
    }
    print(answer)
}
