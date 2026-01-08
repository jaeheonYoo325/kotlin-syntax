package operator

fun main() {
// 2.복합 대입 연산자
    // +=, -=, *=, /=, %=
    var c1: Int = 3
    println("before c1 : ${c1}")
    c1 += 2
    println("after(+=) c1 : ${c1}")

    var c2: Int = 3
    println("before c2 : ${c2}")
    c2 -= 2
    println("after(-=) c2 : ${c2}")

    var c3: Int = 3
    println("before c3 : ${c3}")
    c3 *= 2
    println("after(*=) c3 : ${c3}")

    var c4: Int = 3
    println("before c4 : ${c4}")
    c4 /= 2
    println("after(/=) c4 : ${c4}")

    var c5: Int = 3
    println("before c5 : ${c5}")
    c5 %= 2
    println("after(%=) c5 : ${c5}")

}