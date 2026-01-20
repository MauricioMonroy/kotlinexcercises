package types_and_data_structures.arrays.for_loop_and_arrays

fun main() {
    val n = readln().toInt()
    val array = IntArray(n) { readln().toInt() }
    val numbersToCheck = readln().split(" ").map { it.toInt() }.toSet()
    var foundNumbers = mutableSetOf<Int>()
    for (number in array) {
        if (number in numbersToCheck) {
            foundNumbers.add(number)
        }
    }
    if (foundNumbers.size == numbersToCheck.size) {
        println("YES")
    } else {
        println("NO")
    }
}

// This program reads an integer n and then reads n integers into an array.
// It then reads a set of numbers to check and determines if all those numbers
// are present in the array. If all numbers are found, it prints "YES"; otherwise, it prints "NO".


