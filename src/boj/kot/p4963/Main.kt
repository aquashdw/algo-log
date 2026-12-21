// https://acmicpc.net/problem/4963
package boj.kot.p4963

import java.io.BufferedReader
import java.io.InputStreamReader


fun main() {
    val reader = BufferedReader(InputStreamReader(System.`in`))

    val deltas = arrayOf(
        intArrayOf(0, 1),
        intArrayOf(1, 0),
        intArrayOf(0, -1),
        intArrayOf(-1, 0),
        intArrayOf(1, 1),
        intArrayOf(1, -1),
        intArrayOf(-1, 1),
        intArrayOf(-1, -1),
    )

    val answer = StringBuilder()

    while (true) {
        val line = reader.readLine().trim()
        if (line == "0 0") break
        val size = line.split(" ").stream()
            .mapToInt { it.toInt() }
            .toArray()

        val width = size[0]
        val height = size[1]

        val board = Array(height) {
            reader.readLine().split(" ").stream()
                .mapToInt { it.toInt() }
                .toArray()
        }

        val visited = Array(height) { BooleanArray(width) }

        val checkBounds: (Int, Int) -> Boolean = { y, x ->
            y in 0..<height && x in 0..<width
        }

        val search: (Int, Int) -> Unit = { y, x ->
            val queue = ArrayDeque<IntArray>()
            queue.add(intArrayOf(y, x))
            visited[y][x] = true
            while (queue.isNotEmpty()) {
                val now = queue.removeFirst()
                for (delta in deltas) {
                    val nextY = now[0] + delta[0]
                    val nextX = now[1] + delta[1]
                    if (!checkBounds(nextY, nextX) || visited[nextY][nextX] || board[nextY][nextX] == 0) continue
                    visited[nextY][nextX] = true
                    queue.add(intArrayOf(nextY, nextX))
                }
            }
        }
        var count = 0
        for (i in 0..<height) {
            for (j in 0..<width) {
                if (visited[i][j] || board[i][j] == 0) continue
                search(i, j)
                count++
            }
        }
        answer.append(count).append('\n')
    }
    print(answer)
}
