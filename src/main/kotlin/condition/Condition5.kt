package condition

fun main() {

    var dust: Int = 40
    var result = if (dust <= 35) {
        "밖에 놀러 나간다"
    } else {
        "집에서 논다"
    }

    println("result = ${result}")

}