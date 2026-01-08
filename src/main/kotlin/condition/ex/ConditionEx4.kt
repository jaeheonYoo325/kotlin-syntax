package condition

import java.util.Scanner

/**
 * - 사용자가 금액을 입력합니다.
 * - 금액이 10,000원이 넘으면 10% 할인합니다.
 * - 최종 금액을 출력합니다.
 * - 최종 금액의 변수는 `finalPrice: Int`로 지정해주세요.
 */
fun main() {
    var sc: Scanner = Scanner(System.`in`)
    print("금액을 입력해 주세요: ")
    var price: Int = sc.nextInt();
    var finalPrice: Int = 0

    if (price >= 10000) {
        finalPrice = (price / 100) * 90
    } else {
        finalPrice = price
    }

    println("finalPrice = ${finalPrice}")
}