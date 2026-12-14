class BankAccount(val accountID: String, var balance: Double = 0.0) {

    fun deposit(amount: Double) {
        balance = balance + amount
        println("Deposited $amount -> New balance: $balance")
    }

    fun withdraw(amount: Double) {
        if (amount <= balance) {
            balance = balance - amount
            println("Withdrew $amount -> New balance: $balance")
        } else {
            println("Error: Insufficient balance to withdraw $amount")
        }
    }
}