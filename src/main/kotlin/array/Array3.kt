package array

fun main() {
    // 2차원 배열
    val records = arrayOf(
        arrayOf(1, 2, 3, 4, 5),
        arrayOf(6, 7, 8, 9, 10),
    )

    records[0][2] == 33
    println("records[0][2] = ${records[0][2]}")

    println("===========================")
    println("2차원배열 + for문")
    for (row in records) {
        for (column in row) {
            println("column = ${column}")
        }
    }

    println("===========================")
    println("2차원배열 + records.indices")
    for (rowIndex in records.indices) {
        for (columnIndex in records[rowIndex].indices) {
            println("records[${rowIndex}][${columnIndex}] = ${records[rowIndex][columnIndex]}")
        }
    }
}