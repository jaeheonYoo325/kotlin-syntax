package loop

fun main() {
    // 1 ~ 10까지 실행
    var total: Int = 0
    for (index: Int in 1..10) {
        total += index
    }
    println("total = ${total}")
}