package condition

fun main() {

    var dust: Int = 30
    var result = when (dust) {
        in 0..35 -> {
            "밖에 놀러 나간다"
        }
        else -> {
            "집에서 논다"
        }
    }

    println("result = ${result}")

}