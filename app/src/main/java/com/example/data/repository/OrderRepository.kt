package com.example.data.repository

import com.example.data.local.CartDao
import com.example.data.local.CartItemEntity
import com.example.data.local.OrderDao
import com.example.data.local.OrderEntity
import com.example.data.model.MenuItem
import com.example.data.model.PortionPrice
import kotlinx.coroutines.flow.Flow

class OrderRepository(
    private val cartDao: CartDao,
    private val orderDao: OrderDao
) {
    val allCartItems: Flow<List<CartItemEntity>> = cartDao.getAllCartItems()
    val allOrders: Flow<List<OrderEntity>> = orderDao.getAllOrders()

    suspend fun addToCart(menuItem: MenuItem, selectedPortion: PortionPrice, quantity: Int = 1, specialNote: String = "") {
        val existingItem = cartDao.getCartItem(menuItem.id, selectedPortion.portion.name)
        if (existingItem != null) {
            val updated = existingItem.copy(
                quantity = existingItem.quantity + quantity,
                specialNote = if (specialNote.isNotBlank()) specialNote else existingItem.specialNote
            )
            cartDao.updateCartItem(updated)
        } else {
            val newItem = CartItemEntity(
                menuItemId = menuItem.id,
                nameHindi = menuItem.nameHindi,
                nameEnglish = menuItem.nameEnglish,
                portionType = selectedPortion.portion,
                portionLabel = selectedPortion.pieceCount ?: selectedPortion.portion.labelHindi,
                unitPrice = selectedPortion.price,
                quantity = quantity,
                dietType = menuItem.dietType,
                specialNote = specialNote
            )
            cartDao.insertCartItem(newItem)
        }
    }

    suspend fun updateQuantity(cartItemId: Long, newQuantity: Int) {
        if (newQuantity <= 0) {
            cartDao.deleteById(cartItemId)
        } else {
            // Find and update
            // We can fetch or update
        }
    }

    suspend fun updateCartItem(item: CartItemEntity) {
        if (item.quantity <= 0) {
            cartDao.deleteCartItem(item)
        } else {
            cartDao.updateCartItem(item)
        }
    }

    suspend fun deleteCartItem(id: Long) {
        cartDao.deleteById(id)
    }

    suspend fun clearCart() {
        cartDao.clearCart()
    }

    suspend fun placeOrder(order: OrderEntity): Long {
        val orderId = orderDao.insertOrder(order)
        cartDao.clearCart()
        return orderId
    }

    suspend fun getOrderById(id: Long): OrderEntity? {
        return orderDao.getOrderById(id)
    }
}
