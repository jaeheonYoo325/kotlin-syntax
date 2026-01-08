package function

fun main() {
    println("함수 적용 전")
    val productPrice1: Int = 32000
    val finalPrice1 = productPrice1 / 100 * 90
    println("finalPrice1 = ${finalPrice1}")

    val productPrice2: Int = 50000
    val finalPrice2 = productPrice2 / 100 * 90
    println("finalPrice2 = ${finalPrice2}")

    println("함수 적용 후")
    val productPrice3: Int = 32000
    val finalPrice3 = applySale((productPrice3))
    println("finalPrice4 = ${finalPrice3}")

    val productPrice4: Int = 50000
    var finalPrice4 = applySale(productPrice4)
    println("finalPrice4 = ${finalPrice4}")

}

fun applySale(input: Int): Int {
    return input / 100 * 90
}