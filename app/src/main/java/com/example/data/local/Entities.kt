package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.data.model.DietType
import com.example.data.model.PortionType

@Entity(tableName = "cart_items")
data class CartItemEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val menuItemId: String,
    val nameHindi: String,
    val nameEnglish: String,
    val portionType: PortionType,
    val portionLabel: String,
    val unitPrice: Int,
    val quantity: Int,
    val dietType: DietType,
    val specialNote: String = ""
) {
    val totalPrice: Int get() = unitPrice * quantity
}

@Entity(tableName = "orders")
data class OrderEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val orderNumber: String,
    val customerName: String,
    val customerPhone: String,
    val deliveryAddress: String,
    val orderType: String, // "DELIVERY" or "PICKUP"
    val paymentMode: String, // "COD" or "UPI"
    val itemsSummary: String,
    val totalItemsCount: Int,
    val subtotal: Int,
    val deliveryFee: Int,
    val discount: Int,
    val grandTotal: Int,
    val orderStatus: String, // "PLACED", "PREPARING", "OUT_FOR_DELIVERY", "DELIVERED"
    val timestamp: Long = System.currentTimeMillis(),
    val specialCookingNote: String = ""
)

@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val nameHindi: String,
    val nameEnglish: String,
    val category: String, // e.g. "MOMOS", "ROLLS", "BURGER", "CHOWMEIN", "SANDWICH", "PASTA", or custom
    val dietType: DietType = DietType.VEG,
    val priceHalf: Int = 0,
    val priceFull: Int = 0,
    val taxPercent: Double = 5.0,
    val imageKey: String = "momos", // Key to map to drawable resource
    val descriptionHindi: String = "",
    val descriptionEnglish: String = "",
    val isAvailable: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
)
