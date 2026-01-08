package condition

import java.util.Scanner

/**
 * - 사용자가 나이를 입력합니다.
 * - 나이가 20살 미만이면 30% 할인 해줍니다.
 * - 정가 금액은 20,000원입니다.
 * - 최종 금액의 변수는 `finalPrive: Int로 지정해주세요.
 */
fun main() {
    var sc: Scanner = Scanner(System.`in`)
    print("나이를 입력해 주세요: ")
    var age: Int = sc.nextInt()
    var finalPrice: Int = 0

    if (age < 20) {
        finalPrice = (20000 / 100) * 70
    } else {
        finalPrice = 20000
    }

    println("finalPrice = ${finalPrice}")
}