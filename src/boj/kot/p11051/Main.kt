// https://acmicpc.net/problem/11051
package boj.kot.p11051

import java.io.BufferedReader
import java.io.InputStreamReader


fun main() {
    val reader = BufferedReader(InputStreamReader(System.`in`))
    val (n, k) = (reader.readLine() ?: throw IllegalArgumentException())
        .split(" ")
        .map { it.toInt() }
    if (n == 1 || k == 0 || n == k) {
        println(1)
        return
    }

    val rows = Array(n) { idx -> IntArray(idx + 1) }
    rows[0][0] = 1
    for (i in 1..<n) {
        rows[i][0] = 1
        for (j in 1..<i) {
            rows[i][j] = rows[i - 1][j - 1] + rows[i - 1][j]
            rows[i][j] %= 10007
        }
        rows[i][i] = 1
    }

    println((rows[n - 1][k - 1] + rows[n - 1][k]) % 10007)
}
