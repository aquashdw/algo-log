// https://acmicpc.net/problem/1495
package boj.kot.p20920

import java.io.BufferedReader
import java.io.InputStreamReader


fun main() {
    val reader = BufferedReader(InputStreamReader(System.`in`))
    val info = reader.readLine().split(" ").stream()
        .mapToInt { it.toInt() }
        .toArray()

    val words = info[0]
    val easy = info[1]

    val wordbook = mutableMapOf<String, Int>()
    reader.useLines { lines ->
        lines.take(words)
            .forEach { word ->
                if (word.length >= easy) wordbook[word] = (wordbook[word] ?: 0) + 1
            }
    }
    println(
        wordbook.entries.stream()
            .sorted { entry1, entry2 ->
                if (entry1.value != entry2.value) return@sorted -entry1.value.compareTo(entry2.value)
                else if (entry1.key.length != entry2.key.length) return@sorted -entry1.key.length.compareTo(entry2.key.length)
                else return@sorted entry1.key.compareTo(entry2.key)
            }
            .map { entry -> entry.key }
            .toArray()
            .joinToString("\n")
    )

}
