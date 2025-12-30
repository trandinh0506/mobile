package com.example.ex5

class PaymentProcessor {
    private var selectedStrategy: PaymentMethod? = null

    fun setPaymentMethod(method: PaymentMethod) {
        this.selectedStrategy = method
    }

    fun execute(amount: Double) {
        selectedStrategy?.processPayment(amount) 
            ?: println("Vui lòng chọn phương thức thanh toán!")
    }
}
