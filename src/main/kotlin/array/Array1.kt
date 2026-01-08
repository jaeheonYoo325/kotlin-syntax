package array

fun main() {
    // 배열 생성
    // val array = Array<변수타입>(배열사이즈) { 초기값 }
    val array = Array<Int>(3) {0}

    // 배열 값 입력
    array[0] = 100
    array[1] = 300
    array[2] = 250

    // 배열 값 읽기
    println("array[0] = ${array[0]}")
    println("array[1] = ${array[1]}")
    println("array[2] = ${array[2]}")

    println("===========================")
    println("배열 + for문")
    // 배열 + for문
    for (index: Int in 1..array.size) {
        println("array[${index}] = ${array[index-1]}")
    }

    println("===========================")
    println("array.indices")
    // array.indices
    for (index: Int in array.indices) {
        println("array[${index}] = ${array[index]}")
    }
}