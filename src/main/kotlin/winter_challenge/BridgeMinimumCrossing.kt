package winter_challenge

fun main() {
    val idxMap = mutableMapOf<String, Int>()
    val parent = mutableListOf<Int>()
    val rank = mutableListOf<Int>()
    val degree = mutableListOf<Int>()

    fun makeNode(name: String): Int {
        val idx = parent.size
        idxMap[name] = idx
        parent.add(idx)
        rank.add(0)
        degree.add(0)
        return idx
    }

    fun find(x: Int): Int {
        var r = x
        while (parent[r] != r) {
            parent[r] = parent[parent[r]]
            r = parent[r]
        }
        return r
    }

    fun union(a: Int, b: Int) {
        var ra = find(a)
        var rb = find(b)
        if (ra == rb) return
        when {
            rank[ra] < rank[rb] -> parent[ra] = rb
            rank[rb] < rank[ra] -> parent[rb] = ra
            else -> {
                parent[rb] = ra
                rank[ra]++
            }
        }
    }

    // Read until EOF or blank line
    val lines = generateSequence { readlnOrNull()?.takeIf { it.isNotBlank() } }
    for (line in lines) {
        val parts = line.split(",", limit = 2)
        if (parts.size < 2) continue
        val a = parts[0].trim()
        val b = parts[1].trim()
        val ia = idxMap.getOrPut(a) { makeNode(a) }
        val ib = idxMap.getOrPut(b) { makeNode(b) }
        degree[ia] = degree[ia] + 1
        degree[ib] = degree[ib] + 1
        union(ia, ib)
    }

    if (parent.isEmpty()) {
        println(0)
        return
    }

    val oddPerRoot = mutableMapOf<Int, Int>()
    for (i in parent.indices) {
        val root = find(i)
        if (degree[i] % 2 != 0) oddPerRoot[root] = (oddPerRoot[root] ?: 0) + 1
    }

    var totalAdditional = 0
    val roots = parent.indices.map { find(it) }.toSet()
    for (root in roots) {
        val odd = oddPerRoot[root] ?: 0
        val additional = when (odd) {
            0, 2 -> 0
            else -> (odd / 2) - 1
        }
        totalAdditional += additional
    }

    println(totalAdditional.coerceAtLeast(0))
}
