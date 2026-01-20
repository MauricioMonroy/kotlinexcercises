package winter_challenge

import kotlin.math.absoluteValue

// This program reads the coordinates ('row,col' both 0-7, representing on a 8x8 chessboard) and determines if there are 8 queens placed such that none can attack each other.
// The output shows the number of queen pairs that are attacking each other. If there are no conflicts, prints 0.
fun main() {
    val queens = mutableListOf<Pair<Int, Int>>()
    for (line in generateSequence { readlnOrNull()?.takeIf { it.isNotBlank() } }) {
        val parts = line.split(",")
        if (parts.size != 2) continue
        val row = parts[0].trim().toIntOrNull()
        val col = parts[1].trim().toIntOrNull()
        if (row == null || col == null || row !in 0..7 || col !in 0..7) continue
        queens.add(Pair(row, col))
    }

    var attackingPairs = 0
    for (i in queens.indices) {
        for (j in i + 1 until queens.size) {
            val (r1, c1) = queens[i]
            val (r2, c2) = queens[j]
            if (r1 == r2 || c1 == c2 || (r1 - r2).absoluteValue == (c1 - c2).absoluteValue) {
                attackingPairs++
            }
        }
    }

    println(attackingPairs)
}
