package types_and_data_structures.strings.string_formatting

fun main() {
    val double1 = 1234.5678
    val double2 = -1234.5678

    println(String.format("%f", double1))      //1234.567800
    println(String.format("%f", double2))      //-1234.567800
    println(String.format("% f", double1))     // 1234.567800
    println(String.format("% f", double2))     //-1234.567800

    println(String.format("%(f", double1))     //1234.567800
    println(String.format("%(f", double2))     //(1234.567800)
    println(String.format("%+f", double1))     //+1234.567800
    println(String.format("%,f", double1))     //1,234.567800

    println(String.format("%-15f", double1))   //1234.567800
    println(String.format("%015f", double1))   //00001234.567800
    println(String.format("%15.2f", double1))  //        1234.57
    println(String.format("%.3f", double1))    //1234.568
    println(String.format("%.6f", double1))    //1234.567800

    // Scientific notation
    println(String.format("%e", double1))      //1.234568e+03
    println(String.format("%E", double2))      //-1.234568E+03
    println(String.format("%15.2e", double1))  //       1.23e+03
    println(String.format("%.9E", double1))    //1.234567800E+03

    println(String.format("%g", double1))  //1000.00
    println(String.format("%g", double2))  //1.00000e+07
    println(String.format("%+.5G", double2))  //

    // Additional example
    val value = readln().toDouble()
    val doubleString = String.format("%,.2f", value)
    println(doubleString)
}