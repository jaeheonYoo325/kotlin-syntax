package function

/**
 * fun 함수명(input1: 변수타입, input2: 변수타입, ...): 반환되는 변수타입 {
 *   return 반환값
 * }
 */
fun main() {
    printLoop()
}

fun printLoop() {
    for (index: Int in 1..10) {
        if (index == 5) {
            break
            // return
        }
        println("index = ${index}")
    }
    println("End printLoop()")
}


