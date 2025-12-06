package com.acuenta.fidelizacion.data.repository

import com.acuenta.fidelizacion.data.model.PaymentDue
import com.acuenta.fidelizacion.data.model.PurchaseHistoryItem

class PaymentsRepository {

    fun getUpcomingPayments(): List<PaymentDue> = listOf(
        PaymentDue("10/11/2025", "$3.200", "24/11/2025", "Pendiente"),
        PaymentDue("15/11/2025", "$15.000", "29/11/2025", "Pendiente"),
        PaymentDue("02/11/2025", "$5.500", "16/11/2025", "Pagado"),
        PaymentDue("18/11/2025", "$6.990", "02/12/2025", "Pendiente")
    )

    fun getPurchaseHistory(): List<PurchaseHistoryItem> = listOf(
        PurchaseHistoryItem(1, "54587", "Aceite Vegetal", "$3.500"),
        PurchaseHistoryItem(1, "78965", "Pack Fideos", "$5.000"),
        PurchaseHistoryItem(1, "5497", "Arroz 1 k", "$1.500"),
        PurchaseHistoryItem(1, "2549", "Caja de té", "$2.000")
    )
}
