// https://acmicpc.net/problem/31575
package boj.kot.p31575

import java.io.BufferedReader
import java.io.InputStreamReader
import java.util.stream.IntStream

var n: Int = -1
var m: Int = -1

fun main() {
    val reader = BufferedReader(InputStreamReader(System.`in`))
    val size = reader.readLine().split(" ").stream()
        .mapToInt { it.toInt() }
        .toArray()
    n = size[1]
    m = size[0]

    val map = Array(n) { IntArray(m) }
    IntStream.range(0, n).forEach { i ->
        map[i] = reader.readLine().split(" ").stream()
            .mapToInt { it.toInt() }
            .toArray()
    }

    val start = intArrayOf(0, 0)
    val goal = intArrayOf(n - 1, m - 1)

    map[start[0]][start[1]] = 2
    val queue = ArrayDeque<IntArray>(n * m)
    queue.add(start)
    while (queue.isNotEmpty()) {
        val now = queue.removeFirst()
        val downY = now[0] + 1
        val rightX = now[1] + 1
        if (checkBounds(downY, now[1]) && map[downY][now[1]] == 1) {
            map[downY][now[1]] = 2
            queue.add(intArrayOf(downY, now[1]))
        }
        if (checkBounds(now[0], rightX) && map[now[0]][rightX] == 1) {
            map[now[0]][rightX] = 2
            queue.add(intArrayOf(now[0], rightX))
        }
    }

    println(if (map[goal[0]][goal[1]] == 2) "Yes" else "No")
}

fun checkBounds(y: Int, x: Int): Boolean {
    return y in 0..<n && x in 0..<m
}
