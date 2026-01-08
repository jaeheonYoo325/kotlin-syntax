package loop.ex

import java.util.Scanner

/**
 * 4.*찍기(산)
 * 요구사항
 *  - 사용자가 숫자를 입력합니다.
 *  - 입력한 숫자만큼 산모양을 찍어줍니다.
 *  공백: print(" "), 별: print("*")
 *  사용자 입력: 2
 *  사용자 입력: 4
 *  사용자 입력: 7
 */
fun main() {

    var sc = Scanner(System.`in`)
    print("줄수를 입력해주세요: ")
    var line = sc.nextInt()

    for (row: Int in 1..line) {
        for (space: Int in line - row downTo 1) {
            print(" ")
        }
        for (star: Int in 1 until row * 2) {
            print("*")
        }

        println()
    }
}