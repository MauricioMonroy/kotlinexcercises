package winter_challenge

// The program reads a list of 20 lines, each one containing 20 comma-separated numbers (0-3) representing hazard levels.
// The output prints the minimum number of lives lost on the optimal path from top left (0,0) to bottom right (19,19).
// Starts in the top-left corner of the grid (0,0) and move up, down, left, or right one cell at time.
// The maximum number of lives are 9. The idea is find the path that costs the fewest lives lost.

fun main() {
    val grid = Array(20) { IntArray(20) }
    for (i in 0 until 20) {
        val line = readln().split(",").map { it.toInt() }
        for (j in 0 until 20) {
            grid[i][j] = line[j]
        }
    }

    val directions = listOf(Pair(0, 1), Pair(1, 0), Pair(0, -1), Pair(-1, 0))
    val livesLost = Array(20) { IntArray(20) { Int.MAX_VALUE } }
    livesLost[0][0] = grid[0][0]

    val queue = ArrayDeque<Pair<Int, Int>>()
    queue.add(Pair(0, 0))

    while (queue.isNotEmpty()) {
        val (x, y) = queue.removeFirst()
        for ((dx, dy) in directions) {
            val nx = x + dx
            val ny = y + dy
            if (nx in 0 until 20 && ny in 0 until 20) {
                val newLivesLost = livesLost[x][y] + grid[nx][ny]
                if (newLivesLost < livesLost[nx][ny]) {
                    livesLost[nx][ny] = newLivesLost
                    queue.add(Pair(nx, ny))
                }
            }
        }
    }

    println(livesLost[19][19])
}