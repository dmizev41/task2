fun main() {
    val likes = 211

    val lastDigit = likes % 10
    val lastTwoDigits = likes % 100

    val word : String

    if (lastTwoDigits in 10..19) {
        word = "людям"
    } else if (lastDigit == 1) {
        word = "человеку"
    } else if (lastDigit in 2..4) {
        word = "людям"
    } else {
        word = "людям"
    }

    print("Понравилось $likes $word")
}