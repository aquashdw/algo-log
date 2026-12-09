// https://acmicpc.net/problem/15666
package boj.kot.p15666

import java.io.BufferedReader
import java.io.InputStreamReader

fun main() {
    val reader = BufferedReader(InputStreamReader(System.`in`))
    val nm = reader.readLine().split(" ").stream()
        .mapToInt { it.toInt() }
        .toArray()

//    val n = nm[0]
    val m = nm[1]
    val numbers = reader.readLine().split(" ").stream()
        .distinct()
        .mapToInt { it.toInt() }
        .sorted()
        .toArray()

    val array = IntArray(m)
    val answer = StringBuilder()

    fun build(min: Int = 0, idx: Int = 0) {
        if (idx == m) {
            answer.append(array.asSequence().joinToString(separator = " "))
            answer.append('\n')
            return
        }

        for (i in min..<numbers.size) {
            array[idx] = numbers[i]
            build(i, idx + 1)
        }
    }

    build()
    print(answer)
}
