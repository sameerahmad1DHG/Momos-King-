package com.example.data.model

import com.example.data.local.CartItemEntity

/**
 * Represents the Shopping Cart state and financial calculations
 * including Subtotal, GST/Tax, Packaging Fee, Delivery Fee, and Grand Total.
 */
data class ShoppingCart(
    val items: List<CartItemEntity> = emptyList(),
    val taxRatePercent: Double = 5.0, // 5% GST on Restaurant / Fast Food
    val packagingFee: Int = 10,
    val baseDeliveryFee: Int = 20,
    val freeDeliveryThreshold: Int = 199,
    val discount: Int = 0,
    val couponCode: String = "",
    val isPickupOrder: Boolean = false
) {
    val totalItemCount: Int
        get() = items.sumOf { it.quantity }

    val subtotal: Int
        get() = items.sumOf { it.totalPrice }

    val taxAmount: Int
        get() = if (subtotal > 0) {
            kotlin.math.round((subtotal * taxRatePercent) / 100.0).toInt()
        } else 0

    val effectivePackagingFee: Int
        get() = if (subtotal > 0) packagingFee else 0

    val effectiveDeliveryFee: Int
        get() = when {
            subtotal == 0 -> 0
            isPickupOrder -> 0
            subtotal >= freeDeliveryThreshold -> 0
            else -> baseDeliveryFee
        }

    val grandTotal: Int
        get() = if (subtotal == 0) {
            0
        } else {
            (subtotal + taxAmount + effectivePackagingFee + effectiveDeliveryFee - discount).coerceAtLeast(0)
        }

    val isFreeDeliveryEligible: Boolean
        get() = subtotal >= freeDeliveryThreshold

    val amountNeededForFreeDelivery: Int
        get() = (freeDeliveryThreshold - subtotal).coerceAtLeast(0)
}
