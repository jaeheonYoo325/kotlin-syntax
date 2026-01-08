package loop

fun main() {
    // break ==> 즉시 반복문을 종료십니다.
    // while
    var count: Int = 0
    while (count <= 10) {
        if (count == 5) {
            break;
        }
        println("count=$count")
        count++
    }
}