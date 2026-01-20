package functions.main_function

fun main(args: Array<String>) {
    val arguments: List<String> = if (args.isNotEmpty()) {
        args.toList()
    } else {
        val input = readlnOrNull() ?: ""
        if (input.isBlank()) emptyList() else input.split("\\s+".toRegex())
    }

    when (arguments.size) {
        3 -> {
            println("Argument 1: ${arguments[0]}. It has ${arguments[0].length} characters")
            println("Argument 2: ${arguments[1]}. It has ${arguments[1].length} characters")
            println("Argument 3: ${arguments[2]}. It has ${arguments[2].length} characters")
        }

        else -> println("Invalid number of program arguments")
    }
}