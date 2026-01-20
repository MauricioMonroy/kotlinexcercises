package winter_challenge

// The program reads 10 lines of comma separated sequence of beats (1=hit, 0=rest).
// The output prints the longest contiguos sequence that appears in all 10 drummer's patterns.
fun main() {
    val patterns = mutableListOf<List<Int>>()
    for (i in 0 until 10) {
        val line = readln().split(",").map { it.trim().toInt() }
        patterns.add(line)
    }

    val firstPattern = patterns[0]
    var longestCommonPattern = listOf<Int>()

    for (start in firstPattern.indices) {
        for (end in start + 1..firstPattern.size) {
            val subPattern = firstPattern.subList(start, end)
            if (patterns.all { pattern -> containsSublist(pattern, subPattern) }) {
                if (subPattern.size > longestCommonPattern.size) {
                    longestCommonPattern = subPattern
                }
            }
        }
    }

    println(longestCommonPattern.joinToString(","))
}

fun containsSublist(pattern: List<Int>, subPattern: List<Int>): Boolean {
    for (i in 0..pattern.size - subPattern.size) {
        if (pattern.subList(i, i + subPattern.size) == subPattern) {
            return true
        }
    }
    return false
}
