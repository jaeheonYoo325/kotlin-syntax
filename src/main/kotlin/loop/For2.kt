package loop

fun main() {
    // 1 ~ 9까지 실행
    var total: Int = 0
    for (index: Int in 1 until 10) {
        total += index
    }
    println("total = ${total}")
}