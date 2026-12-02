package types_and_data_structures.strings.string_formatting

fun main() {
    val string = String.format("%s %s!", "Hello", "World")
    println(string) // Output: Hello World!

    // This is an alternative way to format strings in Kotlin
    val string2 = "%s %s!".format("Hello", "World")
    println(string2) // Output: Hello World!

    // If we want print in uppercase just use %S
    val string3 = String.format("%S %S!", "Hello", "World")
    println(string3) // Output: HELLO WORLD!

    // The order can change using parameters for it: %n\$s
    // where n is the argument index (starting from 1)
    // s is the format specifier; and $ is a separator
    val str1 = "Kotlin"
    val str2 = "the best language"

    // %s is used to represent the String value,
    // %1 is used to represent first argument
    // %2 is used to represent second argument
    var str = String.format("%1\$s is %2\$s", str1, str2)
    println(str) // // Kotlin is the best language

    // you can change the order of arguments
    str = String.format("%2\$s is %1\$s", str1, str2)
    println(str) // the best language is Kotlin

    val str3 = "string"
    for (n in 1..15) println("%${n}s".format(str3))
    // Prints the string right-justified in fields of width 1 to 15
}