// https://acmicpc.net/problem/8394
package boj.kot.p8394

import java.io.BufferedReader
import java.io.InputStreamReader


fun main() {
    val reader = BufferedReader(InputStreamReader(System.`in`))
    val n = reader.readLine().toInt()
    var shake = 0
    var shakeNot = 1
    (1..<n).forEach { _ ->
        val nextShake = shakeNot
        val nextShakeNot = (shake + shakeNot) % 10
        shake = nextShake
        shakeNot = nextShakeNot
    }
    println((shake + shakeNot) % 10)

}
