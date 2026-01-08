package function.ex

import java.util.Scanner

/**
 * 1.연산 함수 만들기
 * 요구사항
 *  - 두 숫자를 받아서 연산하는 프로그램을 만들어주세요.
 *  - 연산 기호를 선택하실 수 있습니다.
 *  - 연산하는 로직은 함수로 만들어주세요.(ex. sum, minus, multiply, divide)
 */
fun main() {
    val sc = Scanner(System.`in`)
    print("첫번째 숫자를 입력해주세요.")
    val first = sc.nextInt()
    print("두번째 숫자를 입력해주세요.")
    val second = sc.nextInt()
    println("1.더하기 / 2.빼기 / 3.곱하기 / 4.나누기")
    print("연산을 선택해주세요.")
    val select: Int = sc.nextInt()

    if (select == 1) {
        println(sum(first, second))
    } else if (select == 2) {
        println(minus(first, second))
    } else if (select == 3) {
        println(multiply(first, second))
    } else if (select == 4) {
        println(divide(first, second))
    } else {
        println("예상치 못한 연산기호 입니다.")
    }
}

fun sum(input1: Int, input2: Int): Int {
    return input1 + input2
}

fun minus(input1: Int, input2: Int): Int {
    return input1 - input2
}

fun multiply(input1: Int, input2: Int): Int {
    return input1 * input2
}

fun divide(input1: Int, input2: Int): Int {
    return input1 / input2
}