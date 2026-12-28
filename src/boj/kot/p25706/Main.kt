// https://acmicpc.net/problem/25706
package boj.kot.p25706

import java.io.BufferedReader
import java.io.InputStreamReader


fun main() {
    val reader = BufferedReader(InputStreamReader(System.`in`))
    val n = reader.readLine().toInt()
    val ramps = reader.readLine().split(" ").map { it.toInt() }
    val dp = IntArray(n)
    dp[dp.lastIndex] = 1
    (n - 2 downTo 0).forEach { i ->
        if (ramps[i] == 0) {
            dp[i] = dp[i + 1] + 1
            return@forEach
        }
        if (i + ramps[i] + 1 >= n) {
            dp[i] = 1
            return@forEach
        }

        dp[i] = dp[i + ramps[i] + 1] + 1
    }
    println(dp.joinToString(" "))
}
