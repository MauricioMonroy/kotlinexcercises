package types_and_data_structures.strings.string_formatting

fun main() {
    // %0Nd Leading zeros fill in the indicated width N
    val number = 42
    println("Number with leading zeros: %05d".format(number)) // Output: Number with leading zeros: 00042

    // %,d Comma as a thousand separator
    val largeNumber = 123456789
    println("Large number with commas: %,d".format(largeNumber)) // Output: Large number with commas: 123,456,789

    // %+d Always show the sign of the number
    val positiveNumber = 42
    val negativeNumber = -42
    println("Positive number with sign: %+d".format(positiveNumber)) // Output: Positive number with sign: +42
    println("Negative number with sign: %+d".format(negativeNumber)) // Output: Negative number with sign: -42

    // % d Space for positive sign
    println("Positive number with space: % d".format(positiveNumber)) // Output: Positive number with space:  42
    println("Negative number with space: % d".format(negativeNumber)) // Output: Negative number with space: -42

    // %(d Enclose negative numbers in parentheses
    println("Negative number in parentheses: %(d".format(negativeNumber)) // Output: Negative number in parentheses: (42)

    // Octal and Hexadecimal formatting
    val int1 = 3465
    val int2 = -7896

    println(String.format("%o", int1))     //6611
    println(String.format("%o", int2))     //37777760450
    println(String.format("%#o", int1))    //06611

    println(String.format("%8o", int1))    //    6611
    println(String.format("%-8o", int1))   //6611
    println(String.format("%09o", int1))   //000006611

    println(String.format("%x", int1))     //d89
    println(String.format("%X", int2))     //FFFFE128
    println(String.format("%#X", int1))    //0XD89

    println(String.format("%8x", int1))    //     d89
    println(String.format("%-8X", int1))   //D89
    println(String.format("%09X", int1))   //000000D89
}