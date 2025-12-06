package com.acuenta.fidelizacion.data.model

data class PaymentDue(
    val datePurchase: String,
    val amount: String,
    val dateDue: String,
    val status: String
)
