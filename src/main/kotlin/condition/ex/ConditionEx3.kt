package condition

import java.util.Scanner

/**
 * - 사용자가 점수를 입력합니다.
 * - 점수에 따라 학점을 출력합니다.
 * - 학점
 * 	    - 90점 이상 → "A"
 *	    - 80점 이상 → "B"
 *	    - 70점 이상 → "C"
 *      - 60점 이상 → "D"
 */
fun main() {
    var sc: Scanner = Scanner(System.`in`)
    print("학점을 입력해 주세요: ")
    val score: Int = sc.nextInt()

    // 변수 할당을 이용할 경우
    var result = if (score >= 90) {
        "A"
    } else if (score >= 80) {
        "B"
    } else if (score >= 70) {
        "C"
    } else if (score >= 60) {
        "D"
    } else {
        "F"
    }

    println("${result}학점 입니다.")
}