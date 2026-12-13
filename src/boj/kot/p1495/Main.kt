// https://acmicpc.net/problem/1495
package boj.kot.p1495

import java.io.BufferedReader
import java.io.InputStreamReader


fun main() {
    val reader = BufferedReader(InputStreamReader(System.`in`))
    val info = reader.readLine().split(" ").stream()
        .mapToInt { it.toInt() }
        .toArray()

    val n = info[0]
    val start = info[1]
    val max = info[2]
    val changes = reader.readLine().split(" ").stream()
        .mapToInt { it.toInt() }
        .toArray()
    var lastVolumes = setOf(start)
    for (i in 0..<n) {
        if (lastVolumes.isEmpty()) break
        val nextVolumes = mutableSetOf<Int>()
        val change = changes[i]
        for (volume in lastVolumes) {
            if (volume - change >= 0) nextVolumes.add(volume - change)
            if (volume + change <= max) nextVolumes.add(volume + change)
        }
        lastVolumes = nextVolumes
    }
    println(lastVolumes.stream().mapToInt { it }.max().orElse(-1))
}
