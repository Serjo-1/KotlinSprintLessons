fun main() {
    val price = 1200
    val discountPercent = 15

    val discount = price * discountPercent / 100
    val discountPrice = price - discount
    val economy = price - discountPrice
    println("Скидка : $discountPercent % ")
    println("Цена Скидкой : $discountPrice руб.")
    println("Экономия : $economy руб.")

}