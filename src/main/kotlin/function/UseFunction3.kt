package function

/**
 * fun 함수명(input1: 변수타입, input2: 변수타입, ...): 반환되는 변수타입 {
 *   return 반환값
 * }
 */
fun main() {
    println("getSystemCurrentTime() = ${getSystemCurrentTime()}")
}

// input: X / output: O
fun getSystemCurrentTime(): Long {
    return System.currentTimeMillis()
}

