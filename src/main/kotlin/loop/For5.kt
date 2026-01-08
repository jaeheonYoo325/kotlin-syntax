package loop

fun main() {
    // 10에서 1까지 2씩 감소 실행
    // 10, 8, 6, 4, 2 실행
    for (index: Int in 10 downTo 1 step(2)) {
        println("index = ${index}")
    }

}