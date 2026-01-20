package types_and_data_structures.arrays.for_loop_and_arrays

fun main() {
    val n = readln().toInt()
    val array = IntArray(n) { readln().toInt() }
    val numbersToCheck = readln().split(" ").map { it.toInt() }.toSet()
    for (i in 0 until n - 1) {
        if (array[i] in numbersToCheck && array[i + 1] in numbersToCheck) {
            println("NO")
            return
        }
    }
    println("YES")
}