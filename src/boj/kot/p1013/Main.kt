// https://acmicpc.net/problem/1013
package boj.kot.p1013

import java.io.BufferedReader
import java.io.InputStreamReader
import java.util.stream.Collectors


fun read(line: String, nextIdx: Int = 0): Boolean {
    if (nextIdx == line.length) return true
    // it could be 01, which is a fixed pattern
    if (line.startsWith("01", nextIdx))
        return read(line, nextIdx + 2)

    // if it's not 01, and does not start with 10, it's wrong
    if (!line.startsWith("10", nextIdx))
        return false

    // 10 is required, and now lets count for following 0s and 1s
    var idx = nextIdx + 2
    if (idx == line.length) return false
    if (line[idx] == '1') return false
    // there can be multiple zeros, so go on until it's not
    while (idx < line.length && line[idx] == '0') idx++
    // if there are no more chars, it means line ended with 0, without 1
    // etc. '10000', '1000', '100', ...
    if (idx == line.length)
    // hence, at least 1 or more '1' (100+"1+") is not fulfilled
        return false

    // now idx is the first 1 after preceding zeros
    // then there can be multiple ones, so go on until it's not
    while (idx < line.length && line[idx] == '1') idx++
    // if there are no more chars, it means it ended with 1,
    // which fulfils 100+1+, and it is the ending pattern
    // but this case is done recursively

    // then line[idx] == 0
    // either it's a "10" from "${line[idx - 1]}${line[idx]}"
    // this case is when there are at least 2 "1"s in front
    if (idx - 2 > -1 && line[idx - 2] == '1' && read(line, idx - 1))
        return true

    // or it's a "1111101xxxxx" which matches "01" as next pattern
    // so we keep digging starting from idx
    return read(line, idx)
}


fun main() {
    val reader = BufferedReader(InputStreamReader(System.`in`))
    val n = reader.readLine().toInt()

    println(
        reader.lines().limit(n.toLong())
            .map { line -> if (read(line)) "YES" else "NO" }
            .collect(Collectors.joining("\n")))

}
