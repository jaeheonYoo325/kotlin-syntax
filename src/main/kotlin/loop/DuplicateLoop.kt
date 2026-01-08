package loop

fun main() {
    for (outIndex: Int in 0..3) {
        println("outIndex 시작=$outIndex")
        for (inIndex: Int in 0..3) {
            println("   inIndex 시작=$inIndex")
        }
    }
}