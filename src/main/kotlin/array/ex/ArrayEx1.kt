package array.ex

import kotlin.random.Random

/**
 * 1.가장 작은 수, 가장 큰 수 찾기
 * 요청사항
 *  - 1 ~ 100까지 랜덤한 수를 배열에 저장합니다.
 *  - 가장 작은 수와 가장 큰 수를 찾아 출력합니다.
 */
fun main() {
    // 1 ~ 100까지 랜덤한 수를 배열에 저장
    val randomNumbers = Array(10) { Random.nextInt(100) + 1}
    var min: Int = randomNumbers[0]
    var max: Int = randomNumbers[0]

    for (number in randomNumbers) {
        if (number < min) {
            min = number
        }

        if (number > max) {
            max = number
        }
    }

    println("min = ${min}")
    println("max = ${max}")
}