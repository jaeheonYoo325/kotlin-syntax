package array

fun main() {
    // 배열 생성
    // 2.
    // val array = arrayOf<변수타입>(특정값1, 특정값2, 특정값3)
    val array = arrayOf<Int>(100, 300, 250)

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