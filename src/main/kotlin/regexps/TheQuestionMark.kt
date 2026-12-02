package regexps

fun main() {
    val regex = Regex("cats?") // creating the "cats?" regex

    val stringCat = "cat"
    val stringManyCats = "cats"

    println(regex.matches(stringCat))   // true
    println(regex.matches(stringManyCats))   // true

    // Dot and question mark
    val regexDotQuestionMark = Regex("c.t?s?") // creating the "c.t?s?" regex
    val stringDotQuestionMark = "cut"
    val stringDotQuestionMark2 = "cet"
    val stringDotQuestionMark3 = "ct"
    val stringDotQuestionMark4 = "cst"
    val stringDotQuestionMark5 = "castle"

    println(regexDotQuestionMark.matches(stringDotQuestionMark)) // true
    println(regexDotQuestionMark.matches(stringDotQuestionMark2)) // true
    println(regexDotQuestionMark.matches(stringDotQuestionMark3)) // true
    println(regexDotQuestionMark.matches(stringDotQuestionMark4)) // true
    println(regexDotQuestionMark.matches(stringDotQuestionMark5)) // false // the question mark makes the 's' optional, but the 't' is required
}