package nullsafety

fun main() {
    var name1: String = "김아무개"
    //name1 = null // non-null type 컴파일 오류
    name1.length // 4

    var name2: String? = "이아무개"
    name2 = null

    // 1.조건물을 통해 null 확인하기
    var name3: String = "최아무개"
    // name3.length // 컴파일 오류
    if (name3 != null) {
        println(name3.length) // 4
    }

    // 2.?. 연산자를 통해서 안전하게 호출
    var name4: String? = "최아무개"
    println(name3?.length) // 4

    var name5: String? = null
    println(name5?.length) // null

    // 3. ?: 엘비스 연산자
    var name6: String? = null
    var length = name6?.length ?: 0 // 초기값 지정
    println(length)

    // 4. !!
    // !!은 개발자가 null이 절대 아니라는 전제로 지정
    var name7: String? = null
    // println(name7!!.length) // 값이 null 이면 NullPointerException 예외 발생
}