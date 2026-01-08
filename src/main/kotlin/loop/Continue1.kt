package loop

fun main() {
    // continue ==> 아래 있는 코드들은 건너뛰고 다음 반복을 진행합니다.
    // for
    for (index: Int in 0..10) {
        if (index == 5) {
            continue
        }
        println("index = ${index}")
    }
}