package winter_challenge

// This program calculates the area of star-shaped polygons based on user-provided coordinates.
// Input: Each line contains the coordinates of a vertex in the format "x,y". The input ends with an empty line.
// Output: The area of the star-shaped polygon formed by connecting the vertices in the order they were provided rounded to two decimal places.
fun main() {
    val points = generateSequence { readln().takeIf { it.isNotBlank() } }
        .map { line ->
            val (x, y) = line.split(",").map { it.trim().toDouble() }
            Pair(x, y)
        }
        .toList()

    val area = calculatePolygonArea(points)
    println(String.format("%.2f", area))
}

fun calculatePolygonArea(points: List<Pair<Double, Double>>): Double {
    var area = 0.0
    val n = points.size
    for (i in points.indices) {
        val (x1, y1) = points[i]
        val (x2, y2) = points[(i + 1) % n]
        area += (x1 * y2) - (x2 * y1)
    }
    return kotlin.math.abs(area) / 2.0
}
