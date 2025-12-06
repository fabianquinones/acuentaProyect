package com.acuenta.fidelizacion.data.model

data class PurchaseHistoryItem(
    val quantity: Int,
    val code: String,
    val product: String,
    val price: String
)
