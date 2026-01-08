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

    if (score >= 90) {
        println("A 학점 입니다.")
    } else if (score >= 80) {
        println("B 학점 입니다.")
    } else if (score >= 70) {
        println("C 학점 입니다.")
    } else if (score >= 60) {
        println("D 학점 입니다.")
    } else {
        println("F 학점 입니다.")
    }
}