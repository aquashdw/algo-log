// https://acmicpc.net/problem/1309
package boj.kot.p1309

import java.io.BufferedReader
import java.io.InputStreamReader

fun main() {
    val reader = BufferedReader(InputStreamReader(System.`in`))
    val n = reader.readLine().toInt()

    val dp = Array(3) { IntArray(n) }
    // 왼쪽
    dp[0][0] = 1
    // 오른쪽
    dp[1][0] = 1
    // 없음
    dp[2][0] = 1

    for (i in 1..<n) {
        dp[2][i] = dp[0][i - 1] + dp[1][i - 1] + dp[2][i - 1]
        dp[1][i] = (dp[2][i] - dp[1][i - 1]) % 9901
        dp[0][i] = (dp[2][i] - dp[0][i - 1]) % 9901
        dp[2][i] %= 9901
    }

    println((dp[0][n - 1] + dp[1][n - 1] + dp[2][n - 1]) % 9901)

}
