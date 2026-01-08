package operator

/**
 * 주어진 세 과목의 점수 평균을 출력해주세요.
 */
fun main() {
    val mathScore: Int = 78
    val koreanScore: Int = 88
    val englishScore: Int = 89

    val total = (mathScore + koreanScore + englishScore)
    val average = total / 3
    println("average = ${average}")


}