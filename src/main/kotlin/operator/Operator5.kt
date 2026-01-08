package operator

fun main() {
    // 5.논리 연산자

    // || 연산자 (OR 연산자)
    println("|| 연산자")
    println("true || true : ${true || true}") // true
    println("true || false : ${true || false}") // true
    println("false || true : ${false || true}") // true
    println("false || false : ${false || false}") // true

    // && 연산자 (AND 연산자)
    println("&& 연산자")
    println("true && true : ${true && true}") // true
    println("true && false : ${true && false}") // false
    println("false && true : ${false && true}") // false
    println("false && false : ${false && false}") // false

    // ! 연산자 (NOT 연산자)
    println("! 연산자")
    println(!true) // false
    println(!false) // true

    // 활용
    println("활용")
    var trueValue: Boolean = true
    var falseValue: Boolean = false
    println("trueValue || falseValue : ${trueValue || falseValue}")
    println("trueValue && falseValue : ${trueValue && falseValue}")
    println(!trueValue)
}