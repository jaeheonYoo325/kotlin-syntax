package condition

import java.util.Scanner

/**
 * - 자신의 고객 등급과 구입하고 싶은 물품을 입력해주세요.
 * - 고객 등급에 따라 물품의 할인률이 다르게 적용됩니다.
 *  - VVIP: 30%할인
 *  - VIP: 15%할인
 *  - GOLD: 10%할인
 *  - SILVER : 0% 할인
 */
fun main() {
    var sc: Scanner = Scanner(System.`in`)
    println("1.VVIP / 2.VIP / 3.GOLD / 4.SILVER")
    print("고객 등급을 입력해주세요: ")
    var grade = sc.nextInt()
    println("1.맥북(3,000,000원) / 2.LG 그램(2,500,000원) / 3.삼성 노트북(2,300,000원)")
    print("구입할 물품을 입력해 주세요.")
    var product = sc.nextInt()

    var salePercent = if (grade == 1) {
        30
    } else if(grade == 2) {
        15
    } else if(grade == 3) {
        10
    } else if(grade == 4){
        0
    } else {
        println("예상치 못한 고객 등급을 입력하셨습니다.")
        return
    }

    var productPrice = if (product == 1) {
        3_000_000
    } else if(product == 2) {
        2_500_000
    } else if(product == 3) {
        2_300_000
    } else {
        println("예상치 못한 물품 목록을 입력하셨습니다.")
        return
    }

    var finalPrice = productPrice / 100 * (100 - salePercent)
    println("finalPrice = ${finalPrice}")
}