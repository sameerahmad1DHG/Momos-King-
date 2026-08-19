package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.R
import com.example.data.local.AppDatabase
import com.example.data.local.CartItemEntity
import com.example.data.local.OrderEntity
import com.example.data.local.ProductEntity
import com.example.data.model.DietType
import com.example.data.model.MenuCategory
import com.example.data.model.MenuItem
import com.example.data.model.PortionPrice
import com.example.data.model.PortionType
import com.example.data.model.ShoppingCart
import com.example.data.repository.MenuData
import com.example.data.repository.OrderRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

enum class AppScreen {
    SPLASH,
    HOME,
    MENU,
    CART,
    ORDER_SUCCESS,
    ORDERS_HISTORY,
    CUSTOM_PARTY_ORDER
}

enum class Language {
    HINDI,
    ENGLISH
}

data class FilterState(
    val searchQuery: String = "",
    val selectedCategory: MenuCategory = MenuCategory.ALL,
    val selectedDiet: DietType? = null,
    val selectedCustomCategoryName: String? = null
)

class MomosKingViewModel(application: Application) : AndroidViewModel(application) {
    private val database = AppDatabase.getDatabase(application)
    private val repository = OrderRepository(database.cartDao(), database.orderDao())

    private val _currentScreen = MutableStateFlow(AppScreen.SPLASH)
    val currentScreen: StateFlow<AppScreen> = _currentScreen.asStateFlow()

    private val _language = MutableStateFlow(Language.HINDI)
    val language: StateFlow<Language> = _language.asStateFlow()

    private val _filterState = MutableStateFlow(FilterState())
    val filterState: StateFlow<FilterState> = _filterState.asStateFlow()

    private val _selectedItemForCustomization = MutableStateFlow<MenuItem?>(null)
    val selectedItemForCustomization: StateFlow<MenuItem?> = _selectedItemForCustomization.asStateFlow()

    private val _lastPlacedOrder = MutableStateFlow<OrderEntity?>(null)
    val lastPlacedOrder: StateFlow<OrderEntity?> = _lastPlacedOrder.asStateFlow()

    // Room Database custom products Flow
    val roomProducts: StateFlow<List<ProductEntity>> = database.productDao().getAllProducts()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // In-memory runtime added items
    private val _inMemoryMenuItems = MutableStateFlow<List<MenuItem>>(emptyList())

    // Dynamic Master Menu Items: Base MenuData + In-Memory Items + Room Database Products
    val allMenuItems: StateFlow<List<MenuItem>> = combine(
        _inMemoryMenuItems,
        roomProducts
    ) { inMemory, dbProducts ->
        val roomMappedItems = dbProducts.map { mapProductEntityToMenuItem(it) }
        inMemory + roomMappedItems + MenuData.items
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), MenuData.items)

    // Dynamic Custom Categories
    private val _customCategories = MutableStateFlow<List<String>>(emptyList())
    val customCategories: StateFlow<List<String>> = _customCategories.asStateFlow()

    // Customer Delivery details
    val customerName = MutableStateFlow("राहुल वर्मा")
    val customerPhone = MutableStateFlow("9876543210")
    val deliveryAddress = MutableStateFlow("मेन रोड, गोला बाजार, वार्ड नं 4")
    val orderType = MutableStateFlow("DELIVERY") // "DELIVERY" or "PICKUP"
    val paymentMode = MutableStateFlow("COD") // "COD" or "UPI"
    val specialCookingInstructions = MutableStateFlow("")
    val appliedCoupon = MutableStateFlow("")
    val couponDiscount = MutableStateFlow(0)

    val cartItems: StateFlow<List<CartItemEntity>> = repository.allCartItems
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val ordersHistory: StateFlow<List<OrderEntity>> = repository.allOrders
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Complete ShoppingCart state with taxes, delivery fees, packaging & grand totals
    val shoppingCart: StateFlow<ShoppingCart> = combine(
        cartItems,
        couponDiscount,
        appliedCoupon,
        orderType
    ) { items, discount, coupon, type ->
        ShoppingCart(
            items = items,
            taxRatePercent = 5.0, // 5% GST
            packagingFee = 10,
            baseDeliveryFee = 20,
            freeDeliveryThreshold = 199,
            discount = discount,
            couponCode = coupon,
            isPickupOrder = (type == "PICKUP")
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), ShoppingCart())

    // Backward compatible quick getters
    val cartSubtotal: StateFlow<Int> = cartItems
        .combine(appliedCoupon) { items, _ ->
            items.sumOf { it.totalPrice }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val deliveryFee: StateFlow<Int> = cartSubtotal
        .combine(orderType) { subtotal, type ->
            if (type == "PICKUP" || subtotal == 0) 0
            else if (subtotal >= 199) 0
            else 20
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 20)

    val cartGrandTotal: StateFlow<Int> = combine(cartSubtotal, deliveryFee, couponDiscount) { subtotal, fee, discount ->
        val total = subtotal + fee - discount
        if (total < 0) 0 else total
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    // Filtered menu items considering dynamic items, search, diet, and custom categories
    val filteredMenuItems: StateFlow<List<MenuItem>> = combine(
        _allMenuItems,
        _filterState,
        _language
    ) { items, filter, _ ->
        items.filter { item ->
            val matchesCategory = when {
                filter.selectedCategory == MenuCategory.ALL -> true
                filter.selectedCategory == MenuCategory.CUSTOM && filter.selectedCustomCategoryName != null ->
                    item.customCategoryName.equals(filter.selectedCustomCategoryName, ignoreCase = true)
                else -> item.category == filter.selectedCategory
            }
            val matchesDiet = (filter.selectedDiet == null) || (item.dietType == filter.selectedDiet)
            val matchesSearch = filter.searchQuery.isBlank() ||
                    item.nameHindi.contains(filter.searchQuery, ignoreCase = true) ||
                    item.nameEnglish.contains(filter.searchQuery, ignoreCase = true) ||
                    item.category.titleHindi.contains(filter.searchQuery, ignoreCase = true) ||
                    item.category.titleEnglish.contains(filter.searchQuery, ignoreCase = true) ||
                    (item.customCategoryName?.contains(filter.searchQuery, ignoreCase = true) == true)
            matchesCategory && matchesDiet && matchesSearch
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), MenuData.items)

    init {
        // Automatically transition from splash after delay
        viewModelScope.launch {
            delay(2200)
            if (_currentScreen.value == AppScreen.SPLASH) {
                _currentScreen.value = AppScreen.HOME
            }
        }
    }

    fun navigateTo(screen: AppScreen) {
        _currentScreen.value = screen
    }

    fun toggleLanguage() {
        _language.value = if (_language.value == Language.HINDI) Language.ENGLISH else Language.HINDI
    }

    fun setCategory(category: MenuCategory) {
        _filterState.value = _filterState.value.copy(selectedCategory = category, selectedCustomCategoryName = null)
    }

    fun setCustomCategory(categoryName: String) {
        _filterState.value = _filterState.value.copy(
            selectedCategory = MenuCategory.CUSTOM,
            selectedCustomCategoryName = categoryName
        )
    }

    fun setDietFilter(dietType: DietType?) {
        _filterState.value = _filterState.value.copy(
            selectedDiet = if (_filterState.value.selectedDiet == dietType) null else dietType
        )
    }

    fun setSearchQuery(query: String) {
        _filterState.value = _filterState.value.copy(searchQuery = query)
    }

    fun addNewMenuItem(item: MenuItem) {
        val current = _inMemoryMenuItems.value.toMutableList()
        current.add(0, item) // Put at the top of the in-memory items
        _inMemoryMenuItems.value = current

        item.customCategoryName?.let { newCat ->
            if (newCat.isNotBlank() && !_customCategories.value.contains(newCat)) {
                _customCategories.value = _customCategories.value + newCat
            }
        }
    }

    /**
     * Inserts a new product into the persistent SQLite Room Database
     */
    fun saveProductToRoom(productEntity: ProductEntity, onComplete: () -> Unit = {}) {
        viewModelScope.launch {
            database.productDao().insertProduct(productEntity)
            if (productEntity.category.isNotBlank() && !_customCategories.value.contains(productEntity.category)) {
                _customCategories.value = _customCategories.value + productEntity.category
            }
            onComplete()
        }
    }

    /**
     * Deletes a custom product from the Room Database
     */
    fun deleteProductFromRoom(id: Long, onComplete: () -> Unit = {}) {
        viewModelScope.launch {
            database.productDao().deleteProductById(id)
            onComplete()
        }
    }

    fun openCustomization(item: MenuItem) {
        _selectedItemForCustomization.value = item
    }

    fun closeCustomization() {
        _selectedItemForCustomization.value = null
    }

    fun addItemToCart(menuItem: MenuItem, portionPrice: PortionPrice, quantity: Int = 1, note: String = "") {
        viewModelScope.launch {
            repository.addToCart(menuItem, portionPrice, quantity, note)
            closeCustomization()
        }
    }

    fun updateCartItemQuantity(item: CartItemEntity, delta: Int) {
        viewModelScope.launch {
            val newQty = item.quantity + delta
            if (newQty <= 0) {
                repository.deleteCartItem(item.id)
            } else {
                repository.updateCartItem(item.copy(quantity = newQty))
            }
        }
    }

    fun removeCartItem(item: CartItemEntity) {
        viewModelScope.launch {
            repository.deleteCartItem(item.id)
        }
    }

    fun applyCouponCode(code: String): String {
        val trimmed = code.trim().uppercase(Locale.getDefault())
        return if (trimmed == "MOMOSKING" || trimmed == "GOLABAZAR" || trimmed == "FIRST50") {
            appliedCoupon.value = trimmed
            val discountAmt = if (cartSubtotal.value >= 100) 50 else 20
            couponDiscount.value = discountAmt
            "Coupon Applied! ₹$discountAmt OFF"
        } else {
            "Invalid coupon code"
        }
    }

    fun removeCoupon() {
        appliedCoupon.value = ""
        couponDiscount.value = 0
    }

    fun placeOrder(onSuccess: (OrderEntity) -> Unit) {
        viewModelScope.launch {
            val currentItems = cartItems.value
            if (currentItems.isEmpty()) return@launch

            val timestamp = System.currentTimeMillis()
            val orderNum = "MKG-${SimpleDateFormat("ddMM", Locale.getDefault()).format(Date(timestamp))}-${(1000..9999).random()}"
            val summary = currentItems.joinToString("\n") {
                "${it.quantity}x ${it.nameHindi} (${it.portionLabel}) - ₹${it.totalPrice}"
            }

            val order = OrderEntity(
                orderNumber = orderNum,
                customerName = customerName.value.ifBlank { "ग्राहक" },
                customerPhone = customerPhone.value.ifBlank { "9876543210" },
                deliveryAddress = if (orderType.value == "PICKUP") "पड़ोली चौराहा दुकान से पिकअप" else deliveryAddress.value.ifBlank { "गोला बाजार" },
                orderType = orderType.value,
                paymentMode = paymentMode.value,
                itemsSummary = summary,
                totalItemsCount = currentItems.sumOf { it.quantity },
                subtotal = cartSubtotal.value,
                deliveryFee = deliveryFee.value,
                discount = couponDiscount.value,
                grandTotal = cartGrandTotal.value,
                orderStatus = "PLACED",
                timestamp = timestamp,
                specialCookingNote = specialCookingInstructions.value
            )

            val orderId = repository.placeOrder(order)
            val savedOrder = order.copy(id = orderId)
            _lastPlacedOrder.value = savedOrder
            _currentScreen.value = AppScreen.ORDER_SUCCESS
            onSuccess(savedOrder)
        }
    }

    fun reorder(pastOrder: OrderEntity) {
        // Add sample items or navigate to menu
        _currentScreen.value = AppScreen.MENU
    }
}

/**
 * Maps a Room database ProductEntity to the UI MenuItem model
 */
fun mapProductEntityToMenuItem(entity: ProductEntity): MenuItem {
    val imageRes = when (entity.imageKey) {
        "momos" -> R.drawable.category_momos
        "rolls" -> R.drawable.category_rolls
        "burger" -> R.drawable.category_burger
        "noodles" -> R.drawable.category_noodles
        "sandwich" -> R.drawable.img_food_sandwich
        "pasta" -> R.drawable.img_food_pasta
        "banner" -> R.drawable.hero_momos_banner
        else -> R.drawable.momos_king_logo
    }

    val categoryEnum = try {
        MenuCategory.valueOf(entity.category.uppercase(Locale.getDefault()))
    } catch (e: Exception) {
        MenuCategory.CUSTOM
    }

    val portions = mutableListOf<PortionPrice>()
    if (entity.priceHalf > 0) {
        portions.add(PortionPrice(PortionType.HALF, entity.priceHalf, "5 Pcs / Half"))
    }
    if (entity.priceFull > 0) {
        portions.add(PortionPrice(PortionType.FULL, entity.priceFull, if (entity.priceHalf > 0) "10 Pcs / Full" else null))
    }
    if (portions.isEmpty()) {
        portions.add(PortionPrice(PortionType.STANDARD, 50))
    }

    return MenuItem(
        id = "room_product_${entity.id}",
        nameHindi = entity.nameHindi,
        nameEnglish = entity.nameEnglish,
        category = categoryEnum,
        dietType = entity.dietType,
        prices = portions,
        descriptionHindi = entity.descriptionHindi.ifBlank { "गोला बाजार स्पेशल स्वादिष्ट फ्रेश डिश" },
        descriptionEnglish = entity.descriptionEnglish.ifBlank { "Delicious fresh specialty from Momos King" },
        isNew = true,
        imageRes = imageRes,
        customCategoryName = if (categoryEnum == MenuCategory.CUSTOM) entity.category else null,
        taxPercent = entity.taxPercent
    )
}
