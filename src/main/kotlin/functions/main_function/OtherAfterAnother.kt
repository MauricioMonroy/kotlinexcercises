package functions.main_function

// This main function behaves as follows:
// 1) if args size < 3, calls main (args: Array < String >) with the args input argument. args contains three elements: first, second, and third;
// 2) otherwise prints args elements - each on a new line.
fun main(args: Array<String>) {
    val actualArgs = if (args.size < 3) arrayOf("first", "second", "third") else args
    printThreeArgs(actualArgs)
}

private fun printThreeArgs(args: Array<String>) {
    println(args[0])
    println(args[1])
    println(args[2])
}


