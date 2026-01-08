package loop

fun main() {
    // break ==> 즉시 반복문을 종료십니다.
    // for
    for (index: Int in 0..10) {
        if (index == 5) {
            break
        }
        println("index = ${index}")
    }

}