package regexps

fun main() {
    val string = "cat"
    val regex = string.toRegex()
    // Another way
    // val regex2 = Regex(string)
    println(regex)
}