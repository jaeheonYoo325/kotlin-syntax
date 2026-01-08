package loop

fun main() {
    var name: String = "김아무개"
    println("1.name.length")
    for (index: Int in 1.. name.length) {
        println("index = ${index}")
    }

    println("===================")
    println("2.length")
    var length: Int = 10
    for (index: Int in 1..length) {
        println("index = ${index}")
    }

}