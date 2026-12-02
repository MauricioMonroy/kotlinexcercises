package types_and_data_structures.strings.string_formatting

fun main() {
    val boolean = true

    println(String.format("Boolean value: %b", boolean)) //true in lowercase
    println(String.format("Boolean value: %B", boolean)) //TRUE in uppercase
    println(String.format("|%(07d - %.6f - %4B|", -107, 12.34, true))
}