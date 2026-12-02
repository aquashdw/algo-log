// https://acmicpc.net/problem/1105
package boj.kot.p1105

import java.io.BufferedReader
import java.io.InputStreamReader


fun main() {
    val reader = BufferedReader(InputStreamReader(System.`in`))
    val tokens = reader.readLine().split(" ")

    val left = tokens[0]
    val right = tokens[1]

    if (left.length != right.length) {
        println(0)
        return
    }

    var count = 0
    for (i in 0..<left.length) {
        if (left[i] != right[i]) break
        if (left[i] == '8') count++
    }
    println(count)
}
