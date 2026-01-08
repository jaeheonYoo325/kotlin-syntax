package loop

fun main() {
    // continue ==> 아래 있는 코드들은 건너뛰고 다음 반복을 진행합니다.
    // while
    var count: Int = 0
    while (count <= 10) {
        count++
        if (count == 5) {
            continue
        }
        println("count=$count")
    }
}