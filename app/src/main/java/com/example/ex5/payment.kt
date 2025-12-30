package com.example.ex5

abstract class PaymentMethod {
    abstract val name: String
    abstract val logoResId: Int 

    abstract fun processPayment(amount: Double)
}
