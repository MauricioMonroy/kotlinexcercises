package regexps

fun main() {
    val regex = Regex(".?. rings?")

    val input = readln()
    println(regex.matches(input))
}