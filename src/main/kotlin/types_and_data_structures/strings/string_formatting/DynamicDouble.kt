package types_and_data_structures.strings.string_formatting

fun doubleFormat(value: Double, width: Int, precision: Int): String {
    return String.format("%${width}.${precision}f", value)
}

fun main() {
    val input = readln().trim()
    val (value, width, precision) = input.split(" ").map { it.toDouble() }
    val formattedString = doubleFormat(value, width.toInt(), precision.toInt())
    println(formattedString)
}