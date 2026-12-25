package kh.com.pengsong.androidfeature.test

class BankAccount(
    val owner: String,
    initialBalance: Double
) {
    var balance: Double = initialBalance
        private set

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
        }
    }

    fun withdraw(amount: Double) {
        if (amount > 0 && amount <= balance) {
            balance -= amount
        }
    }
}

fun main() {
    val account = BankAccount("Dara", 100.0)

    account.deposit(50.0)
    account.withdraw(30.0)

    println(account.owner)
    println(account.balance)
}