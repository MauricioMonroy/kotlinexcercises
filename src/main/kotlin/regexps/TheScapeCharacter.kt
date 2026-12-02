package regexps

fun main() {
    val regex = Regex("cats\\?")
    // the backslash is used to escape the question mark, so it is treated as a literal character rather than a special regex character.

    val stringCat = "cat"
    val stringManyCats = "cats"
    val stringManyCatsWithQuestionMark = "cats?"

    println(regex.matches(stringCat)) // false
    println(regex.matches(stringManyCats)) // false
    println(regex.matches(stringManyCatsWithQuestionMark)) // true
}