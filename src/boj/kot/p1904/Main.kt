// https://acmicpc.net/problem/1904
package boj.kot.p1904

import java.io.BufferedReader
import java.io.InputStreamReader


fun main() {
    val reader = BufferedReader(InputStreamReader(System.`in`))
    val n = reader.readLine().toInt()

    val dp = IntArray(n + 1)
    dp[0] = 1
    dp[1] = 1
    for (i in 2..n) dp[i] = (dp[i - 1] + dp[i - 2]) % 15746
    println(dp[n])
}
