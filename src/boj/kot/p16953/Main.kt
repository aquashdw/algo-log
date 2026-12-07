// https://acmicpc.net/problem/16953
package boj.kot.p16953

import java.io.BufferedReader
import java.io.InputStreamReader

fun main() {
    val reader = BufferedReader(InputStreamReader(System.`in`))
    val path = reader.readLine().split(" ").stream().mapToLong { it.toLong() }.toArray()
    val start = path[0]
    val goal = path[1]
    if (start == goal) {
        println(0)
        return
    }

    val queue = ArrayDeque<LongArray>()
    queue.add(longArrayOf(start, 1))

    var answer = -1L

    while (!queue.isEmpty()) {
        val now = queue.removeFirst()
        val step = now[1]

        val nextL = now[0] * 2
        val nextR = now[0] * 10 + 1
        if (nextL == goal || nextR == goal) {
            answer = step + 1
            break
        }
        if (nextL < goal) queue.add(longArrayOf(nextL, step + 1))
        if (nextR < goal) queue.add(longArrayOf(nextR, step + 1))
    }

    println(answer)
}
