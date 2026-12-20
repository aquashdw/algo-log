// https://acmicpc.net/problem/34926
package boj.kot.p34926

import java.io.BufferedReader
import java.io.InputStreamReader


fun main() {
    val reader = BufferedReader(InputStreamReader(System.`in`))
    val info = reader.readLine().split(" ").stream()
        .mapToInt { it.toInt() }
        .toArray()
    val k = info[1]
    val route = reader.readLine()
    val queue = ArrayDeque<Int>()
    queue.add(0)
    val visited = BooleanArray(info[0])
    visited[0] = true
    while (queue.isNotEmpty()) {
        val now = queue.removeFirst()
        if (now + k < info[0] && route[now + k] != '#' && !visited[now + k]) {
            queue.add(now + k)
            visited[now + k] = true
        }
        if (now + 1 < info[0] && route[now + 1] != '#' && !visited[now + 1]) {
            queue.add(now + 1)
            visited[now + 1] = true
        }
    }

    if (visited.last()) println("YES")
    else println("NO")
}
