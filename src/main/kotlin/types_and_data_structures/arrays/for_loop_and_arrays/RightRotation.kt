package types_and_data_structures.arrays.for_loop_and_arrays

fun main() {
    val n = readln().toInt()
    if (n == 0) return
    val arr = List(n) { readln().toInt() }
    val numberToShift = readln().toInt() % n
    val shifted = arr.takeLast(numberToShift) + arr.dropLast(numberToShift)
    println(shifted.joinToString(" "))
}