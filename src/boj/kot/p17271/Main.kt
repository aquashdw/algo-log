// https://acmicpc.net/problem/17271
package boj.kot.p17271

import java.io.BufferedReader
import java.io.InputStreamReader

fun main() {
    val reader = BufferedReader(InputStreamReader(System.`in`))
    val (n, m) = reader.readLine().split(" ").map { it.toInt() }

    val dp = IntArray(n + 1)
    dp[0] = 1
    (1..n).forEach { i ->
        dp[i] = dp[i - 1]
        if (i - m >= 0) dp[i] += dp[i - m]
        dp[i] %= 1_000_000_007
    }
    println(dp.last())
}
