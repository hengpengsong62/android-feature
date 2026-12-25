package kh.com.pengsong.androidfeature.test


abstract class Payment {

    abstract fun pay(amount: Double)

    fun showMessage() {
        println("Processing payment...")
    }
}

// Child class
class ABA : Payment() {

    override fun pay(amount: Double) {
        println("Paid $amount using ABA")
    }
}

// Another child class
class ACLEDA : Payment() {

    override fun pay(amount: Double) {
        println("Paid $amount using ACLEDA")
    }
}

fun main() {

    val payment: Payment = ABA()

    payment.showMessage()
    payment.pay(50.0)
}
