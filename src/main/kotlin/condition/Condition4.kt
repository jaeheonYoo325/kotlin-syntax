package condition

fun main() {

    var number: Int = 20

    when (number) {
        in 1..10 -> {
            println("number는 1 ~ 10 사이입니다.")
        }
        20 -> {
            println("number는 20입니다.")
        }
        30 -> {
            println("number는 30입니다.")
        }
        else -> {
            println("number에 예상치 못한 값이 입력되었습니다.")
        }
    }

}