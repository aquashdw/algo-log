package boj.kot.p1213

import java.io.BufferedReader
import java.io.InputStreamReader
import java.util.*

// https://acmicpc.net/problem/1213
fun main() {
    val reader = BufferedReader(InputStreamReader(System.`in`))
    val counts = IntArray(26)
    reader.readLine().forEach { char ->
        counts[char - 'A']++
    }

    var odds = -1

    for ((idx, count) in counts.withIndex()) {
        if (count % 2 != 0) {
            if (odds == -1) odds = idx
            else {
                println("I'm Sorry Hansoo")
                return
            }
        }
    }

    val answer = StringBuilder()
    for (i in 0..<26) {
        val count = counts[i] / 2
        answer.append("${(i + 65).toChar()}".repeat(count))
        counts[i] - count
    }
    if (odds != -1) {
        answer.append("${(odds + 65).toChar()}")
        counts[odds]--
    }
    for (i in 25 downTo 0) {
        val count = counts[i] / 2
        answer.append("${(i + 65).toChar()}".repeat(count))
        counts[i] - count
    }

    println(answer)
}
