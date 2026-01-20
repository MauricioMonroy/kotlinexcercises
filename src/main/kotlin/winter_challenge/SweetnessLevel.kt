package winter_challenge

import kotlin.math.abs
import kotlin.math.ceil

fun main() {
    val targetSweetnessLevel = readln().toInt()
    val availableSweetnessLevels = readln().split(",").map { it.trim().toInt() }

    if (availableSweetnessLevels.size < 2) {
        println(targetSweetnessLevel)
        return
    }

    var closestAverage = Int.MAX_VALUE
    var minDifference = Double.MAX_VALUE

    for (i in availableSweetnessLevels.indices) {
        for (j in i + 1 until availableSweetnessLevels.size) {
            val a = availableSweetnessLevels[i]
            val b = availableSweetnessLevels[j]
            val average = (a + b) / 2.0
            val difference = abs(average - targetSweetnessLevel)
            if (difference < minDifference) {
                minDifference = difference
                closestAverage = ceil(average).toInt()
            }
        }
    }

    println(closestAverage)
}