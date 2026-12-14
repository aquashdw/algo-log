// https://acmicpc.net/problem/2193
package boj.kot.p2193

import java.io.BufferedReader
import java.io.InputStreamReader
import java.util.*


fun main() {
    val reader = BufferedReader(InputStreamReader(System.`in`))
    val n = reader.readLine().toInt()
    val dp = Array(n + 1) { _ -> LongArray(2) }
    dp[1][0] = 0
    dp[1][1] = 1
    for (i in 2..n) {
        dp[i][0] = dp[i - 1][0] + dp[i - 1][1]
        dp[i][1] = dp[i - 1][0]
    }
    println(Arrays.stream(dp[n]).sum())
}
