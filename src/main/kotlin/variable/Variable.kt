package variable

fun main() {
    // var/val 변수명: 변수타입 = 초기화값
    var name: String = "김아무개"
    val age: Int = 10
    val alive: Boolean = true

    name = "이아무개"
    //age = 9; // 컴파일 오류

    //val in: Int = 0 // 변수가 예약어이면 컴파일 오류
    val `in`: Int = 0

    var age1: Int;
    age1 = 10
    println("age1=$age1")
}