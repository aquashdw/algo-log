// https://acmicpc.net/problem/18352
package boj.kot.p18352

import java.io.BufferedReader
import java.io.InputStreamReader


fun main() {
    val reader = BufferedReader(InputStreamReader(System.`in`))
    val (n, m, k, x) = reader.readLine().split(" ").map { it.toInt() }
    val adjList = Array<MutableList<Int>>(n + 1) { mutableListOf() }
    (0..<m).forEach { _ ->
        val (start, end) = reader.readLine().split(" ").map { it.toInt() }
        adjList[start].add(end)
    }

    val queue = ArrayDeque<Int>(n)
    queue.add(x)
    val visited = IntArray(n + 1) { -1 }
    visited[x] = 0
    while (queue.isNotEmpty()) {
        val now = queue.removeFirst()
        if (visited[now] == k) break
        for (next in adjList[now]) {
            if (visited[next] != -1) continue
            visited[next] = visited[now] + 1
            queue.add(next)
        }
    }

    val result = (1..n).filter { visited[it] == k }.joinToString("\n")
    println(result.ifBlank { "-1" })
}
