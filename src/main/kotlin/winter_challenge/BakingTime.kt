// Read multiple lines. Each line contains the format Int1,Int2,Int3:Int4:Int5... etc.
// Int1 = action_id; Int2 = duration of action in minutes; Int3 and subsequents = list of actions that must be completed before this action can start.
// If there are 'none' instead an Int in dependencies then there are no dependencies. Example: 5,20,2:3 means action 5 takes 20 minutes and depends on actions 2 and 3.
// Output the minimum time in minutes to complete all actions using up to 11 workers who can work in parallel on different actions.
// At each time step, among all actions whose dependencies are complete, prioritize scheduling those on the critical path first (actions that would delay the overall completion if delayed).
// Non-critical actions still have a priority based on their action_id (lower id = higher priority).


package winter_challenge

fun main() {
    data class Action(
        val id: Int,
        val duration: Int,
        val dependencies: List<Int>,
        val dependents: MutableList<Int> = mutableListOf(),
        var remaining: Int = duration,
        var criticalPath: Int = 0,
        var started: Boolean = false,
        var completed: Boolean = false
    )

    // Read all non-empty lines until EOF
    val rawLines = generateSequence { readlnOrNull()?.takeIf { it.isNotBlank() } }

    // Parse lines: accept both ',' and ':' as separators, "none" means no dependencies
    data class Raw(val id: Int, val duration: Int, val deps: List<Int>)

    val raws = mutableListOf<Raw>()
    for (line in rawLines) {
        val unified = line.replace(":", ",")
        val tokens = unified.split(",").map { it.trim() }.filter { it.isNotEmpty() }
        if (tokens.size < 2) continue
        val id = tokens[0].toInt()
        val duration = tokens[1].toInt()
        val deps = if (tokens.size <= 2) {
            emptyList()
        } else {
            tokens.subList(2, tokens.size).filter { it.lowercase() != "none" }.map { it.toInt() }
        }
        raws.add(Raw(id, duration, deps))
    }

    // Create actions map
    val actions = mutableMapOf<Int, Action>()
    for (r in raws) {
        actions[r.id] = Action(r.id, r.duration, r.deps.toList())
    }
    // Ensure any referenced dependency exists (create stub if missing with duration 0)
    for (r in raws) {
        for (d in r.deps) {
            if (!actions.containsKey(d)) {
                actions[d] = Action(d, 0, emptyList())
            }
        }
    }

    // Build dependents
    for (a in actions.values) {
        for (dep in a.dependencies) {
            actions[dep]?.dependents?.add(a.id)
        }
    }

    // Compute critical path length (duration + max children's critical path) with memoization
    fun computeCP(a: Action): Int {
        if (a.criticalPath > 0) return a.criticalPath
        if (a.dependents.isEmpty()) {
            a.criticalPath = a.duration
        } else {
            val maxChild = a.dependents.map { id -> computeCP(actions.getValue(id)) }.maxOrNull() ?: 0
            a.criticalPath = a.duration + maxChild
        }
        return a.criticalPath
    }
    for (a in actions.values) computeCP(a)

    val workers = MutableList(11) { -1 } // worker -> actionId or -1 if idle
    var currentTime = 0

    // If no actions, finish immediately
    if (actions.isEmpty()) {
        println(0)
        return
    }

    while (actions.values.any { !it.completed }) {
        // Find available actions: not started, not completed, all dependencies completed
        val available = actions.values.filter { act ->
            !act.started && !act.completed &&
                    act.dependencies.all { depId -> actions[depId]?.completed == true }
        }.sortedWith(compareByDescending<Action> { it.criticalPath }.thenBy { it.id }).toMutableList()

        // Assign to idle workers by priority
        for (i in workers.indices) {
            if (workers[i] == -1 && available.isNotEmpty()) {
                val next = available.removeAt(0)
                next.started = true
                // ensure remaining is at least the original duration (in case of stubs)
                if (next.remaining <= 0) next.remaining = next.duration
                workers[i] = next.id
            }
        }

        // If nothing is assigned and no workers are busy but some tasks remain (cyclic or unresolved),
        // break to avoid infinite loop.
        val anyBusy = workers.any { it != -1 }
        if (!anyBusy && available.isEmpty()) {
            // Either all remaining actions have dependencies that can't be satisfied
            // (cyclic/missing) — treat as finished to avoid hang, or print current time.
            break
        }

        // Advance one minute: workers do work
        currentTime++
        for (i in workers.indices) {
            val aid = workers[i]
            if (aid != -1) {
                val act = actions.getValue(aid)
                act.remaining--
                if (act.remaining <= 0) {
                    act.completed = true
                    workers[i] = -1
                }
            }
        }
    }

    println(currentTime)
}


