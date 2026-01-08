package loop

fun main() {
    // 1 ~ 10까지, 2씩 증가 실행
    // 1, 3, 5, 7, 9 실행
    for (index: Int in 1.. 10 step(2)) {
        println("index = ${index}")
    }

}