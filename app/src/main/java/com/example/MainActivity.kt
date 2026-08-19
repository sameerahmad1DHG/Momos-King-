package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.ui.components.AppTopBar
import com.example.ui.components.CartBottomBar
import com.example.ui.components.PortionSelectionSheet
import com.example.ui.screens.CartScreen
import com.example.ui.screens.CustomPartyOrderScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.MenuScreen
import com.example.ui.screens.OrderHistoryScreen
import com.example.ui.screens.OrderSuccessScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.theme.BrandBlack
import com.example.ui.theme.MomosKingTheme
import com.example.ui.viewmodel.AppScreen
import com.example.ui.viewmodel.MomosKingViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: MomosKingViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MomosKingTheme {
                MomosKingApp(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun MomosKingApp(viewModel: MomosKingViewModel) {
    val currentScreen by viewModel.currentScreen.collectAsState()
    val language by viewModel.language.collectAsState()
    val filterState by viewModel.filterState.collectAsState()
    val filteredItems by viewModel.filteredMenuItems.collectAsState()
    val cartItems by viewModel.cartItems.collectAsState()
    val ordersHistory by viewModel.ordersHistory.collectAsState()
    val selectedItemForCustomization by viewModel.selectedItemForCustomization.collectAsState()
    val lastPlacedOrder by viewModel.lastPlacedOrder.collectAsState()
    val shoppingCart by viewModel.shoppingCart.collectAsState()

    val subtotal by viewModel.cartSubtotal.collectAsState()
    val deliveryFee by viewModel.deliveryFee.collectAsState()
    val discount by viewModel.couponDiscount.collectAsState()
    val grandTotal by viewModel.cartGrandTotal.collectAsState()
    val appliedCoupon by viewModel.appliedCoupon.collectAsState()

    val customerName by viewModel.customerName.collectAsState()
    val customerPhone by viewModel.customerPhone.collectAsState()
    val deliveryAddress by viewModel.deliveryAddress.collectAsState()
    val orderType by viewModel.orderType.collectAsState()
    val paymentMode by viewModel.paymentMode.collectAsState()
    val cookingNote by viewModel.specialCookingInstructions.collectAsState()

    val totalCartCount = shoppingCart.totalItemCount

    Scaffold(
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            if (currentScreen != AppScreen.SPLASH && currentScreen != AppScreen.CART && currentScreen != AppScreen.ORDER_SUCCESS && currentScreen != AppScreen.MENU) {
                AppTopBar(
                    language = language,
                    cartItemCount = totalCartCount,
                    onLanguageToggle = { viewModel.toggleLanguage() },
                    onCartClick = { viewModel.navigateTo(AppScreen.CART) },
                    onHistoryClick = { viewModel.navigateTo(AppScreen.ORDERS_HISTORY) },
                    onLogoClick = { viewModel.navigateTo(AppScreen.HOME) }
                )
            }
        },
        containerColor = BrandBlack,
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(BrandBlack)
        ) {
            AnimatedContent(
                targetState = currentScreen,
                transitionSpec = { fadeIn() togetherWith fadeOut() },
                label = "screen_transition"
            ) { screen ->
                when (screen) {
                    AppScreen.SPLASH -> {
                        SplashScreen(
                            language = language,
                            onGetStarted = { viewModel.navigateTo(AppScreen.HOME) }
                        )
                    }

                    AppScreen.HOME -> {
                        HomeScreen(
                            filteredItems = filteredItems,
                            filterState = filterState,
                            language = language,
                            onSearchChange = { viewModel.setSearchQuery(it) },
                            onCategorySelect = {
                                viewModel.setCategory(it)
                                viewModel.navigateTo(AppScreen.MENU)
                            },
                            onDietFilterSelect = { viewModel.setDietFilter(it) },
                            onItemClick = { viewModel.openCustomization(it) },
                            onQuickAdd = { item, portion -> viewModel.addItemToCart(item, portion) },
                            onSpecialPartyClick = { viewModel.navigateTo(AppScreen.CUSTOM_PARTY_ORDER) },
                            onBrowseMenuClick = { viewModel.navigateTo(AppScreen.MENU) }
                        )
                    }

                    AppScreen.MENU -> {
                        MenuScreen(
                            filteredItems = filteredItems,
                            filterState = filterState,
                            shoppingCart = shoppingCart,
                            language = language,
                            onSearchChange = { viewModel.setSearchQuery(it) },
                            onCategorySelect = { viewModel.setCategory(it) },
                            onDietFilterSelect = { viewModel.setDietFilter(it) },
                            onItemClick = { viewModel.openCustomization(it) },
                            onQuickAdd = { item, portion -> viewModel.addItemToCart(item, portion) },
                            onQuantityChange = { item, delta -> viewModel.updateCartItemQuantity(item, delta) },
                            onRemoveCartItem = { viewModel.removeCartItem(it) },
                            onCheckout = { viewModel.navigateTo(AppScreen.CART) },
                            onAddNewProduct = { viewModel.addNewMenuItem(it) },
                            onBack = { viewModel.navigateTo(AppScreen.HOME) }
                        )
                    }

                    AppScreen.CART -> {
                        CartScreen(
                            cartItems = cartItems,
                            subtotal = subtotal,
                            deliveryFee = deliveryFee,
                            discount = discount,
                            grandTotal = grandTotal,
                            appliedCoupon = appliedCoupon,
                            customerName = customerName,
                            customerPhone = customerPhone,
                            deliveryAddress = deliveryAddress,
                            orderType = orderType,
                            paymentMode = paymentMode,
                            cookingNote = cookingNote,
                            language = language,
                            onCustomerNameChange = { viewModel.customerName.value = it },
                            onCustomerPhoneChange = { viewModel.customerPhone.value = it },
                            onDeliveryAddressChange = { viewModel.deliveryAddress.value = it },
                            onOrderTypeChange = { viewModel.orderType.value = it },
                            onPaymentModeChange = { viewModel.paymentMode.value = it },
                            onCookingNoteChange = { viewModel.specialCookingInstructions.value = it },
                            onApplyCoupon = { viewModel.applyCouponCode(it) },
                            onRemoveCoupon = { viewModel.removeCoupon() },
                            onUpdateQuantity = { item, delta -> viewModel.updateCartItemQuantity(item, delta) },
                            onRemoveItem = { viewModel.removeCartItem(it) },
                            onBackToMenu = { viewModel.navigateTo(AppScreen.HOME) },
                            onPlaceOrder = {
                                viewModel.placeOrder { /* Handled in VM */ }
                            }
                        )
                    }

                    AppScreen.ORDER_SUCCESS -> {
                        OrderSuccessScreen(
                            order = lastPlacedOrder,
                            language = language,
                            onBackToHome = { viewModel.navigateTo(AppScreen.HOME) }
                        )
                    }

                    AppScreen.ORDERS_HISTORY -> {
                        OrderHistoryScreen(
                            orders = ordersHistory,
                            language = language,
                            onBackToHome = { viewModel.navigateTo(AppScreen.HOME) },
                            onReorder = { viewModel.reorder(it) }
                        )
                    }

                    AppScreen.CUSTOM_PARTY_ORDER -> {
                        CustomPartyOrderScreen(
                            language = language,
                            onBack = { viewModel.navigateTo(AppScreen.HOME) }
                        )
                    }
                }
            }

            // Floating Bottom Cart Bar when browsing Home / Menu
            if ((currentScreen == AppScreen.HOME || currentScreen == AppScreen.MENU) && totalCartCount > 0) {
                CartBottomBar(
                    itemCount = totalCartCount,
                    subtotal = subtotal,
                    language = language,
                    onViewCartClick = { viewModel.navigateTo(AppScreen.CART) },
                    modifier = Modifier.align(Alignment.BottomCenter)
                )
            }

            // Portion Customization Bottom Sheet
            selectedItemForCustomization?.let { item ->
                PortionSelectionSheet(
                    item = item,
                    language = language,
                    onDismiss = { viewModel.closeCustomization() },
                    onAddToCart = { mItem, portion, qty, note ->
                        viewModel.addItemToCart(mItem, portion, qty, note)
                    }
                )
            }
        }
    }
}
