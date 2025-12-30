package com.example.ex5

import com.example.ex5.R

class PayPalPayment : PaymentMethod() {
    override val name = "PayPal"
    override val logoResId = R.drawable.ic_paypal

    override fun processPayment(amount: Double) {
        println("Thanh toán $amount qua PayPal: Đang mở trình duyệt...")
    }
}

class GooglePayPayment : PaymentMethod() {
    override val name = "Google Pay"
    override val logoResId = R.drawable.ic_google_pay

    override fun processPayment(amount: Double) {
        println("Thanh toán $amount qua Google Pay: Đang xác thực vân tay...")
    }
}

class ApplePayPayment : PaymentMethod() {
    override val name = "Apple Pay"
    override val logoResId = R.drawable.ic_apple_pay

    override fun processPayment(amount: Double) {
        println("Thanh toán $amount qua Apple Pay: Đang quét FaceID...")
    }
}
