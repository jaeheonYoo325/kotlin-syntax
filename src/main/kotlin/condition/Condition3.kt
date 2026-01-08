package condition

/**
 * 미세먼지 농도가 0~15 일 경우 좋음
 * 미세먼지 농도가 16~35 일 경우 보통
 * 미세먼지 농도가 36~75 일 경우 나쁨
 * 미세먼지 농도가 75 초과일 경우 매우 나쁨
 */
fun main() {

    var dust: Int = 17

    if (dust <= 15) {
        println("좋음")
    } else if (dust <= 35) {
        println("보통")
    } else if (dust <= 75) {
        println("나쁨")
    } else {
        println("매우 나쁨")
    }
}