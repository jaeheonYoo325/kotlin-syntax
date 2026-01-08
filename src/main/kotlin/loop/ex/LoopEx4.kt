package loop.ex

import java.util.Scanner

/**
 * 3.구구단 출력하기#2
 * 요구사항
 *  - 사용자가 숫자를 입력합니다.
 *  - 입력한 숫자의 구구단을 출력합니다.
 */
fun main() {

    var sc = Scanner(System.`in`)
    print("숫자를 입력해주세요: ")
    var number = sc.nextInt()

    for (outIndex: Int in 1..number) {
        for (i: Int in 1..9) {
            println("$outIndex X $i = ${outIndex * i}")
        }
    }
    
}