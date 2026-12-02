package types_and_data_structures.strings.string_formatting

fun printOctAndHex(value: Int) {
    val octal = Integer.toOctalString(value)
    val hexadecimal = Integer.toHexString(value)

    println("0$octal 0x$hexadecimal")
}

fun main() {
    val value = readln().toInt()
    printOctAndHex(value)
}
