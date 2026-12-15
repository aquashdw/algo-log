// https://acmicpc.net/problem/17212
package boj.kot.p17212

import java.io.BufferedReader
import java.io.InputStreamReader

fun main() {
    val reader = BufferedReader(InputStreamReader(System.`in`))
    val n = reader.readLine().toInt()

    val dp = IntArray((n + 1).coerceAtLeast(8))
    dp[0] = 0
    dp[1] = 1
    dp[2] = 1
    dp[3] = 2
    dp[4] = 2
    dp[5] = 1
    dp[6] = 2
    dp[7] = 1
    for (i in 8..n) {
        dp[i] = intArrayOf(
            dp[i - 1] + 1,
            dp[i - 2] + 1,
            dp[i - 5] + 1,
            dp[i - 7] + 1,
        ).min()
    }
    println(dp[n])
}
