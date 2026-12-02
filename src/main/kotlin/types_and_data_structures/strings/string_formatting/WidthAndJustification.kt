package types_and_data_structures.strings.string_formatting

fun main() {
    val str = "String"
    for (n in 1..15) println("%${n}s".format(str))
    // Prints the string right-justified in fields of width 1 to 15

    // Left-justified we can use a negative width
    // For example, the next code prints "   Hello    World"
    val s1 = String.format("%8s %8s", "Hello", "World")
    println(s1)

    // Then left-justified, prints "Hello    World   "
    val s2 = String.format("%-8s %-8s", "Hello", "World")
    println(s2)
}