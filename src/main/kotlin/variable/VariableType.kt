package variable

fun main() {
    // 정수형 타입 (Integer types)
    // var/val 변수명: 변수타입(생략 가능) = 초기화값
    val one: Int = 1 // Int
    val threeBillion: Long = 3000000000 // Long
    val oneLong = 1L // Long
    val oneInt = 1 // Int
    val oneByte: Byte = 1
    val threeBillionUnderbar = 3_000_000_000

    println("${one::class.java}")
    println("one=${one}")
    println("${threeBillion::class.java}")
    println("threeBillion=${threeBillion}")
    println("${oneLong::class.java}")
    println("oneLong=${oneLong}")
    println("${oneInt::class.java}")
    println("oneInt=${oneInt}")
    println("${oneByte::class.java}")
    println("oneInt=${oneByte}")
    println("${threeBillionUnderbar::class.java}")
    println("threeBillionUnderbar=${threeBillionUnderbar}")

    println("=======================")

    // 실수형 타입(Floating-point types)
    val pi: Double = 3.14
    val e = 2.7182818284
    val eFloat = 2.7182818284f

    println("${pi::class.java}")
    println("pi=${pi}")
    println("${e::class.java}")
    println("e=${e}")
    println("${eFloat::class.java}")
    println("eFloat=${eFloat}")

    println("=======================")

    // Boolean
    val isAlive: Boolean = false
    println("${isAlive::class.java}")
    println("isAlive=${isAlive}")

    println("=======================")

    // String
    val name1: String = "김아무개"
    println("${name1::class.java}")
    println("name1=${name1}")

    // 문자열 사이에 변수를 선언
    val name2: String = "이아무개"
    val age: Int = 10
    println("이름은 ${name2}이고 나이는 ${age}입니다.")
}