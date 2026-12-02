package regexps

fun main() {
    // Simple matching
    val regex3 = Regex("cat")

    val stringCat = "cat"
    val stringDog = "dog"
    val stringCatDog = "catDog"

    println(regex3.matches(stringCat)) // true
    println(regex3.matches(stringDog)) // false
    println(regex3.matches(stringCatDog)) // false

    // Exact matching
    val regex4 = Regex("cat")
    val stringCat2 = "The cat is eating."

    println(regex4.matchAt(stringCat2, 4)?.value) // cat
    println(regex4.matchAt(stringCat2, 5)?.value) // null

    // Matching at a specific index and returning a boolean
    val regex5 = Regex("cat")
    val stringCat3 = "The cat is eating."

    println(regex5.matchesAt(stringCat3, 4)) // true
    println(regex5.matchesAt(stringCat3, 5)) // false
}