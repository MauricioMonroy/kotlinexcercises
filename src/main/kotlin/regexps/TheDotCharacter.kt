package regexps

fun main() {
    val regex = Regex("cat.") // creating the "cat." regex

    val stringCat = "cat."
    val stringEmotionalCat = "cat!"
    val stringCatWithSpace = "cat "
    val stringCatN = "cat\n"

    println(regex.matches(stringCat))   // true
    println(regex.matches(stringEmotionalCat))   // true
    println(regex.matches(stringCatWithSpace))  // true
    println(regex.matches(stringCatN))  //false // the dot does not match the newline character
}