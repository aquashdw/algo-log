// https://acmicpc.net/problem/1406
package boj.kot.p1406

import java.io.BufferedReader
import java.io.InputStreamReader


fun main() {
    val reader = BufferedReader(InputStreamReader(System.`in`))
    val front = ArrayDeque<Char>(600000)
    val back = ArrayDeque<Char>(600000)
    reader.readLine().forEach { front.add(it) }
    val n = reader.readLine().toInt()
    reader.useLines { lines ->
        lines.take(n)
            .forEach { line ->
                val tokens = line.split(" ")
                val command = tokens[0]
                if (command == "L") {
                    if (front.isNotEmpty()) back.addFirst(front.removeLast())
                    return@forEach
                }
                if (command == "D") {
                    if (back.isNotEmpty()) front.addLast(back.removeFirst())
                    return@forEach
                }
                if (command == "B") {
                    if (front.isNotEmpty()) front.removeLast()
                    return@forEach
                }
                front.add(tokens[1][0])
            }
    }
    println(front.joinToString("") + back.joinToString(""))
}
