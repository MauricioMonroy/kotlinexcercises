package winter_challenge

fun main() {
    // Read and initial name of the being
    // Read the list of bidirectional relationships in the format "A,B"
    // Output the name of the being who is furthest from the starting one. If multiple beings are at the same maximum distance, output the one that comes first alphabetically.
    val startBeing = readln().trim()
    val relationships = generateSequence { readln().takeIf { it.isNotBlank() } }.toList()
    val graph = mutableMapOf<String, MutableList<String>>()
    for (relation in relationships) {
        val (a, b) = relation.split(",").map { it.trim() }
        graph.computeIfAbsent(a) { mutableListOf() }.add(b)
        graph.computeIfAbsent(b) { mutableListOf() }.add(a)
    }
    val visited = mutableSetOf<String>()
    val queue = ArrayDeque<Pair<String, Int>>()
    queue.add(Pair(startBeing, 0))
    visited.add(startBeing)
    var maxDistance = 0
    val furthestBeings = mutableListOf<String>()
    while (queue.isNotEmpty()) {
        val (currentBeing, distance) = queue.removeFirst()
        if (distance > maxDistance) {
            maxDistance = distance
            furthestBeings.clear()
            furthestBeings.add(currentBeing)
        } else if (distance == maxDistance) {
            furthestBeings.add(currentBeing)
        }
        for (neighbor in graph[currentBeing] ?: emptyList()) {
            if (neighbor !in visited) {
                visited.add(neighbor)
                queue.add(Pair(neighbor, distance + 1))
            }
        }
    }
    println(furthestBeings.minOrNull())
}