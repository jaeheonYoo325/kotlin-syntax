package array.ex

import java.util.Scanner
import kotlin.random.Random

/**
 * 1.5개의 정수를 입력받아 평균내기
 * 요청사항
 *  - 5개의 숫자를 입력 받습니다.
 *  - 5개의 숫자의 평균을 출력해주세요.
 */
fun main() {
    val sc = Scanner(System.`in`)
    val array = Array<Int>(5) {0}
    for (index in array.indices) {
        print("숫자를 입력해주세요: ")
        array[index] = sc.nextInt()
    }

    var total: Int = 0
    for (value in array) {
        total += value
    }
    val average = total / array.size
    println("average = ${average}")
}