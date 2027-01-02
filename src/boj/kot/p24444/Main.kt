// https://acmicpc.net/problem/24444
package boj.kot.p24444

import java.io.BufferedReader
import java.io.InputStreamReader


fun main() {
    val reader = BufferedReader(InputStreamReader(System.`in`))
    val (n, m, r) = reader.readLine().split(" ").map { it.toInt() }
    val adjList = Array(n + 1) { mutableListOf<Int>() }
    (0..<m).forEach { _ ->
        val (node1, node2) = reader.readLine().split(" ").map { it.toInt() }
        adjList[node1].add(node2)
        adjList[node2].add(node1)
    }

    for (list in adjList) list.sort()

    val queue = ArrayDeque<Int>()
    queue.add(r)
    val visited = IntArray(n + 1) { 0 }
    visited[r] = 1
    var sequence = 2
    while (queue.isNotEmpty()) {
        val now = queue.removeFirst()
        for (next in adjList[now]) {
            if (visited[next] != 0) continue
            queue.add(next)
            visited[next] = sequence
            sequence++
        }
    }
    println(visited.drop(1).joinToString("\n"))
}
