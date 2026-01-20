package winter_challenge

// The program count the number of contentions during a fork pick among elves standing in a circle.
// Input: logs of actions separated by newline. Each log contains name of the elf, action (pick or release) and an id of a fork, all separated by comma. Example: Jingle,pick,3
// Output: Total number of contentions (attempts to pick up a fork that's already held by another elf).
// Order of elves and forks around the table:
// Jingle - Fork_1 - Sparkle - Fork_2 - Tinsel - Fork_3 - Holly - Fork_4 - (back to) Jingle

fun main() {
    val listOfElvesAndPicks = generateSequence { readln().takeIf { it.isNotBlank() } }.toList()
    val forksInUse = mutableSetOf<String>()
    var contentionCount = 0
    for (log in listOfElvesAndPicks) {
        val (elf, action, forkId) = log.split(",").map { it.trim() }
        when (action) {
            "pick" -> {
                if (forkId in forksInUse) {
                    contentionCount++
                } else {
                    forksInUse.add(forkId)
                }
            }

            "release" -> {
                forksInUse.remove(forkId)
            }
        }
    }
    println(contentionCount)
}