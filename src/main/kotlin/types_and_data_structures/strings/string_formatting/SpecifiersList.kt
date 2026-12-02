package types_and_data_structures.strings.string_formatting

fun main() {
    // %s - String
    val name = "Alice"
    println("Hello, %s!".format(name))

    // %d - Integer
    val age = 30
    println("I am %d years old.".format(age))

    // %o, %#o - Octal
    val number = 10
    println("Octal: %o".format(number))
    println("Octal with prefix: %#o".format(number))

    // %x, %#x - Hexadecimal
    println("Hexadecimal: %x".format(number))
    println("Hexadecimal with prefix: %#x".format(number))

    // %f - Floating-point
    val pi = 3.14159
    println("Pi: %f".format(pi))

    // %e, %E - Scientific notation
    println("Scientific (lowercase): %e".format(pi))
    println("Scientific (uppercase): %E".format(pi))

    // %b, %B - Boolean
    val isKotlinFun = true
    println("Is Kotlin fun? %b".format(isKotlinFun))
    println("Is Kotlin fun? %B".format(isKotlinFun))

    // %c, %C - Character
    val char = 'K'
    println("Character: %c".format(char))
    println("Character (uppercase): %C".format(char))

    // %n - New line
    println("First Line%nSecond Line".format())

    // %% - Literal percent sign
    println("Completion: 100%%".format())
}