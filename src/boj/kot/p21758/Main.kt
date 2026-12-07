// https://acmicpc.net/problem/21758
package boj.kot.p21758

import java.io.BufferedReader
import java.io.InputStreamReader

fun main() {
    val reader = BufferedReader(InputStreamReader(System.`in`))
    val n = reader.readLine().toInt()
    val honeyPath = reader.readLine().split(" ").stream()
        .mapToInt { it.toInt() }.toArray()
    val lrHoneyPath = IntArray(n)
    lrHoneyPath[0] = honeyPath[0]
    val rlHoneyPath = IntArray(n)
    rlHoneyPath[n - 1] = honeyPath[n - 1]
    for (i in 1..<n) {
        lrHoneyPath[i] = lrHoneyPath[i - 1] + honeyPath[i]
        rlHoneyPath[n - i - 1] = honeyPath[n - i - 1] + rlHoneyPath[n - i]
    }

    // sum both leftmost
    var farRightMax = 0
    for (i in 1..<n) {
        farRightMax = maxOf(
            farRightMax,
            lrHoneyPath[n - 1] * 2 - lrHoneyPath[0] - lrHoneyPath[i] - honeyPath[i]
        )
    }

    // sum both rightmost
    var farLeftMax = 0
    for (i in n - 2 downTo 1) {
        farLeftMax = maxOf(
            farLeftMax,
            rlHoneyPath[0] * 2 - rlHoneyPath[n - 1] - rlHoneyPath[i] - honeyPath[i]
        )
    }

    // split bees
    var splitMax = 0
    for (i in 1..<n) {
        splitMax = maxOf(splitMax, lrHoneyPath[i] + rlHoneyPath[i] - lrHoneyPath[0] - rlHoneyPath[n - 1])
    }

    println(maxOf(farRightMax, farLeftMax, splitMax))
}
