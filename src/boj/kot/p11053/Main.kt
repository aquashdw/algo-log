// https://acmicpc.net/problem/11053
package boj.kot.p11053

import java.io.BufferedReader
import java.io.InputStreamReader


fun binSearch(numbers: List<Int>, target: Int): Int {
    var start = 0
    var end = numbers.size - 1

    while (start <= end) {
        val mid = start + (end - start) / 2
        if (numbers[mid] < target) start = mid + 1
        else end = mid - 1
    }

    return start
}

fun main() {
//    val numbers = mutableListOf(2, 4, 6, 8, 10)
//    for (target in 0..11)
//        println("${target}: ${binSearch(numbers, target)}")
    val reader = BufferedReader(InputStreamReader(System.`in`))

    val n = reader.readLine().toInt()
    val numbers = reader.readLine().split(" ").stream()
        .mapToInt { it.toInt() }
        .toArray()
    val tails = mutableListOf<Int>()
    for (number in numbers) {
        val idx = binSearch(tails, number)
        if (idx == tails.size) tails.add(number)
        else tails[idx] = number
    }

    println(tails.size)
}
