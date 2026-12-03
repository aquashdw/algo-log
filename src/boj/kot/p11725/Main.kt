// https://acmicpc.net/problem/11725
package boj.kot.p11725

import java.io.BufferedReader
import java.io.InputStreamReader


fun main() {
    val reader = BufferedReader(InputStreamReader(System.`in`))
    val nodes = reader.readLine().toInt()
    val parents = (0..nodes).map { 0 }.toIntArray()
    val adjList = Array(nodes + 1) { HashSet<Int>() }
    reader.useLines { lines ->
        lines.take(nodes - 1)
            .map { line ->
                line.split(" ").stream()
                    .mapToInt { it.toInt() }
                    .toArray()
            }
            .forEach { edge ->
                adjList[edge[0]].add(edge[1])
                adjList[edge[1]].add(edge[0])
            }
    }

    val queue = ArrayDeque<Int>(nodes)
    queue.add(1)
    parents[1] = 1
    (0..<nodes - 1).forEach { _ ->
        val now = queue.removeFirst()
        for (next in adjList[now]) {
            if (parents[next] != 0) continue
            parents[next] = now
            queue.add(next)
        }
    }
//    println(parents.contentToString())
    println((2..nodes).joinToString("\n") { parents[it].toString() })
}
