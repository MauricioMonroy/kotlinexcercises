package winter_challenge

fun main() {
    // The program read a list of passwords from input each one separated in a new line and find the strongest password following three rules:
    // 1. Base password security is its length
    // 2. Every password should have at least: one uppercase letter, one lowercase letter, one digit and one special character.
    //    If any of these categories are missing, multiply base score by 0.75 for each missing category.
    // 3. Every password should minimize repeated characters. If at least 30% of password consist of the same character,
    //    subtract the number of occurrences of that character from the base score (applied only to the most frequent character).
    val passwords = generateSequence { readln().takeIf { it.isNotBlank() } }.toList()
    var strongestPassword = ""
    var highestScore = 0.0
    for (password in passwords) {
        var score = password.length.toDouble()

        // Check for character categories
        val hasUppercase = password.any { it.isUpperCase() }
        val hasLowercase = password.any { it.isLowerCase() }
        val hasDigit = password.any { it.isDigit() }
        val hasSpecial = password.any { !it.isLetterOrDigit() }

        if (!hasUppercase) score *= 0.75
        if (!hasLowercase) score *= 0.75
        if (!hasDigit) score *= 0.75
        if (!hasSpecial) score *= 0.75

        // Check for repeated characters
        val charFrequency = password.groupingBy { it }.eachCount()
        val maxFrequency = charFrequency.values.maxOrNull() ?: 0
        if (maxFrequency >= 0.3 * password.length) {
            score -= maxFrequency
        }

        // Update the strongest password if current one is stronger
        if (score > highestScore) {
            highestScore = score
            strongestPassword = password
        }
    }
    println(strongestPassword)
}