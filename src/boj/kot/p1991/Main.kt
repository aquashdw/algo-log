// https://acmicpc.net/problem/1991
package boj.kot.p1991

import java.io.BufferedReader
import java.io.InputStreamReader

val answer = StringBuilder()
val tree = mutableMapOf<Char, CharArray>()

fun preorder(now: Char) {
    answer.append(now)
    val children = tree[now] ?: throw IllegalStateException()
    if (children[0] != '.') preorder(children[0])
    if (children[1] != '.') preorder(children[1])
}

fun inorder(now: Char) {
    val children = tree[now] ?: throw IllegalStateException()
    if (children[0] != '.') inorder(children[0])
    answer.append(now)
    if (children[1] != '.') inorder(children[1])
}

fun postorder(now: Char) {
    val children = tree[now] ?: throw IllegalStateException()
    if (children[0] != '.') postorder(children[0])
    if (children[1] != '.') postorder(children[1])
    answer.append(now)
}


fun main() {
    val reader = BufferedReader(InputStreamReader(System.`in`))
    val nodes = reader.readLine().toInt()

    reader.useLines { lines ->
        lines.take(nodes)
            .map { line -> line.split(" ") }
            .forEach { edge ->
                tree[edge[0][0]] = charArrayOf(edge[1][0], edge[2][0])
            }
    }
    preorder('A')
    answer.append('\n')
    inorder('A')
    answer.append('\n')
    postorder('A')
    println(answer)
}
