package regexps

fun main() {
    val report = readln()
    val regex = Regex(".? wrong answers?")
     println(regex.matches(report))
}