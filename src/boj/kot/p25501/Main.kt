// https://acmicpc.net/problem/25501
package boj.kot.p25501

import java.io.BufferedReader
import java.io.InputStreamReader

fun main() {
    val reader = BufferedReader(InputStreamReader(System.`in`))
    val tests = reader.readLine().toInt()
    val answer = StringBuilder()

    (0..<tests).forEach { _ ->
        val input = reader.readLine()
        val len = input.length
        var count = 0
        var success = 1
        for (i in 0..<len / 2 + 1) {
            count++
            if (input[i] != input[len - 1 - i]) {
                success = 0
                break
            }
        }
        answer.append("$success $count\n")
    }
    println(answer)
}
