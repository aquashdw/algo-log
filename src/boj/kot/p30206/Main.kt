// https://acmicpc.net/problem/30206
package boj.kot.p30206

import java.io.BufferedReader
import java.io.InputStreamReader


fun main() {
    val reader = BufferedReader(InputStreamReader(System.`in`))
    val info = reader.readLine().split(" ").stream()
        .mapToInt { it.toInt() }
        .toArray()

    val nodes = info[0]
    val edges = info[1]

    val adjList = Array<MutableList<Int>>(nodes + 1) { mutableListOf() }
    reader.useLines { lines ->
        lines.take(edges)
            .forEach { line ->
                val edge = line.split(" ").stream()
                    .mapToInt { it.toInt() }
                    .toArray()
                adjList[edge[0]].add(edge[1])
                adjList[edge[1]].add(edge[0])
            }
    }

    val queue = ArrayDeque<Int>()
    val parents = IntArray(nodes + 1)
    val depths = IntArray(nodes + 1) { Int.MAX_VALUE }
    depths[1] = 0
    queue.add(1)
    while (queue.isNotEmpty()) {
        val now = queue.removeFirst()
        for (next in adjList[now]) {
            val nextDepth = depths[now] + 1
            if (depths[next] > nextDepth || (depths[next] == nextDepth && parents[next] > now)) {
                parents[next] = now
                depths[next] = nextDepth
                queue.add(next)
            }
        }
    }

    depths[0] = 0
    val depthsCount = IntArray(depths.max() + 1)
    for (i in 1..nodes) {
        depthsCount[depths[i]]++
    }
    var total = 1L
    for (count in depthsCount) {
        total *= count + 1
        total %= 1_000_000_007
    }
    println(total - 1)
}
