package winter_challenge

import java.time.Instant
import java.time.format.DateTimeParseException

fun parseInstantOrNull(s: String?): Instant? {
    if (s == null) return null
    return try {
        Instant.parse(s)
    } catch (e: DateTimeParseException) {
        null
    }
}

/**
 * Returns true if `ts` is within [start, end].
 * If startInstant or endInstant are null, falls back to string comparison if needed.
 */
fun inRange(ts: String, start: String?, end: String?, startInstant: Instant?, endInstant: Instant?): Boolean {
    // If Instants parsed successfully, use them
    if (startInstant != null || endInstant != null) {
        val tsInstant = parseInstantOrNull(ts)
        if (tsInstant != null) {
            if (startInstant != null && tsInstant < startInstant) return false
            if (endInstant != null && tsInstant > endInstant) return false
            return true
        }
        // fall through to string comparison if timestamp can't be parsed
    }

    // Lexicographical comparison as fallback (works for ISO-like sortable timestamps)
    if (start != null && ts < start) return false
    if (end != null && ts > end) return false
    return true
}

fun main() {
    // Read start and end timestamps (empty line = unbounded)
    val rawStart = readlnOrNull()?.ifBlank { null }
    val rawEnd = readlnOrNull()?.ifBlank { null }

    // Try parse Instants for more robust comparison
    val startInstant = parseInstantOrNull(rawStart)
    val endInstant = parseInstantOrNull(rawEnd)

    // Normalize start/end order if both present and comparable as instants
    var start = rawStart
    var end = rawEnd
    var sInstant = startInstant
    var eInstant = endInstant
    if (sInstant != null && eInstant != null && sInstant > eInstant) {
        // swap
        val tmpS = start; start = end; end = tmpS
        val tmpI = sInstant; sInstant = eInstant; eInstant = tmpI
    } else if (sInstant == null && start != null && end != null && start > end) {
        // fallback swap for lexicographic timestamps
        val tmp = start; start = end; end = tmp
    }

    val errorCounts = mutableMapOf<String, Int>()
    while (true) {
        val line = readlnOrNull() ?: break
        if (line.isBlank()) break
        val parts = line.trim().split("\\s+".toRegex(), 2)
        if (parts.size < 2) continue
        val timestamp = parts[0]
        val errorMessage = parts[1]
        if (!inRange(timestamp, start, end, sInstant, eInstant)) continue
        errorCounts[errorMessage] = errorCounts.getOrDefault(errorMessage, 0) + 1
    }

    val mostCommonError = errorCounts.maxByOrNull { it.value }?.key
    if (mostCommonError != null) {
        println(mostCommonError)
    }
}




