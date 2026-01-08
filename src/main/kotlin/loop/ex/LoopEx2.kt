package loop.ex

import java.util.Scanner

/**
 * 1.누적 합 계산
 * 사용자가 숫자를 입력합니다.
 * 1부터 사용자가 입력한 숫자까지 모두 더한 값을 출력합니다.
 * while문
 */
fun main() {

    var sc = Scanner(System.`in`)
    print("숫자를 입력해주세요: ")
    var number = sc.nextInt()

    var count = 1
    var total = 0
    while (count <= number) {
        total += count
        count++;
    }

    println("total = ${total}")
}