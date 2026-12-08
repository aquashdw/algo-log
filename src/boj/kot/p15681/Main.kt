// https://acmicpc.net/problem/15681
package boj.kot.p15681

import java.io.BufferedReader
import java.io.InputStreamReader

lateinit var descendants: IntArray
val adjList = mutableListOf<MutableSet<Int>>()

fun dfs(now: Int) {
    descendants[now] = 1
    for (next in adjList[now]) {
        if (descendants[next] != -1) continue
        dfs(next)
        descendants[now] += descendants[next]
    }
    return
}

fun main() {
    val reader = BufferedReader(InputStreamReader(System.`in`))
    val info = reader.readLine().split(" ").stream()
        .mapToInt { it.toInt() }
        .toArray()
    val n = info[0]
    descendants = IntArray(n + 1) { -1 }
    val root = info[1]
    val q = info[2]

    (0..n).forEach { _ ->
        adjList.add(mutableSetOf())
    }

    (0..<n - 1).forEach { _ ->
        val edge = reader.readLine().split(" ").stream()
            .mapToInt { it.toInt() }
            .toArray()
        adjList[edge[0]].add(edge[1])
        adjList[edge[1]].add(edge[0])
    }

    dfs(root)

    println(reader.useLines { lines ->
        lines.take(q)
            .map { it.toInt() }
            .map { descendants[it] }
            .joinToString(separator = "\n") { it.toString() }
    })
}
