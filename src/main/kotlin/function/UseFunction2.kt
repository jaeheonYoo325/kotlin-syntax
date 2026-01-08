package function

/**
 * fun 함수명(input1: 변수타입, input2: 변수타입, ...): 반환되는 변수타입 {
 *   return 반환값
 * }
 */
fun main() {
    val value1: Int = 10
    val value2: Int = 20
    printSumResult(value1, value2)
}

// input: O / output: X
fun printSumResult(a: Int, b: Int) {
    println("printSumResult= ${a + b}")
}