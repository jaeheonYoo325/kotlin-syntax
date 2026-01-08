package operator

/**
 * 세과목의 점수를 제공합니다.
 * 60점 미만이면 Fail 입니다.
 * 세 과목 중 하나라도 Fail이면 결과는 Fail 입니다.
 * Pass인지 Fail인지 결과를 출력해주세요.
 */
fun main() {
    val mathScore: Int = 60
    val koreanScore: Int = 70
    val englishScore: Int = 90

    val mathResult: Boolean = mathScore >= 60
    val koreanResult: Boolean = koreanScore >= 60
    val englishResult: Boolean = englishScore >= 60

    var result = mathResult && koreanResult && englishResult
    println("result = ${result}")
}