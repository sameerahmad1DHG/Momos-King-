package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.DeliveryDining
import androidx.compose.material.icons.filled.Discount
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.QrCode
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.local.CartItemEntity
import com.example.ui.components.DietaryIndicator
import com.example.ui.theme.BrandBlack
import com.example.ui.theme.BrandDarkBorder
import com.example.ui.theme.BrandDarkCard
import com.example.ui.theme.BrandDarkSurface
import com.example.ui.theme.BrandGold
import com.example.ui.theme.BrandGoldLight
import com.example.ui.theme.BrandRed
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.viewmodel.Language

@Composable
fun CartScreen(
    cartItems: List<CartItemEntity>,
    subtotal: Int,
    deliveryFee: Int,
    discount: Int,
    grandTotal: Int,
    appliedCoupon: String,
    customerName: String,
    customerPhone: String,
    deliveryAddress: String,
    orderType: String,
    paymentMode: String,
    cookingNote: String,
    language: Language,
    onCustomerNameChange: (String) -> Unit,
    onCustomerPhoneChange: (String) -> Unit,
    onDeliveryAddressChange: (String) -> Unit,
    onOrderTypeChange: (String) -> Unit,
    onPaymentModeChange: (String) -> Unit,
    onCookingNoteChange: (String) -> Unit,
    onApplyCoupon: (String) -> String,
    onRemoveCoupon: () -> Unit,
    onUpdateQuantity: (CartItemEntity, Int) -> Unit,
    onRemoveItem: (CartItemEntity) -> Unit,
    onBackToMenu: () -> Unit,
    onPlaceOrder: () -> Unit,
    modifier: Modifier = Modifier
) {
    var couponInput by remember { mutableStateOf("") }
    var couponMessage by remember { mutableStateOf("") }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(BrandBlack)
            .padding(horizontal = 16.dp)
            .testTag("cart_screen")
    ) {
        // Top Header
        item {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 14.dp)
            ) {
                IconButton(onClick = onBackToMenu, modifier = Modifier.testTag("cart_back_btn")) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = BrandGold
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                Image(
                    painter = painterResource(id = R.drawable.momos_king_logo),
                    contentDescription = "MOMOS KING Logo",
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                )

                Spacer(modifier = Modifier.width(10.dp))

                Column {
                    Text(
                        text = if (language == Language.HINDI) "आपका ऑर्डर (Cart)" else "Your Order",
                        color = TextPrimary,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "MOMOS KING (गोला बाजार)",
                        color = BrandGold,
                        fontSize = 11.sp
                    )
                }
            }
        }

        if (cartItems.isEmpty()) {
            item {
                EmptyCartView(language = language, onBackToMenu = onBackToMenu)
            }
        } else {
            // Delivery / Pickup Toggle
            item {
                OrderTypeToggle(
                    orderType = orderType,
                    language = language,
                    onSelect = onOrderTypeChange
                )
                Spacer(modifier = Modifier.height(14.dp))
            }

            // Items List
            item {
                Text(
                    text = if (language == Language.HINDI) "चयनित व्यंजन (${cartItems.size})" else "Order Items (${cartItems.size})",
                    color = BrandGoldLight,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }

            items(cartItems, key = { it.id }) { item ->
                CartItemRow(
                    item = item,
                    language = language,
                    onIncrease = { onUpdateQuantity(item, 1) },
                    onDecrease = { onUpdateQuantity(item, -1) },
                    onDelete = { onRemoveItem(item) }
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            // Customer Contact & Address Form
            item {
                Spacer(modifier = Modifier.height(12.dp))
                CustomerDetailsCard(
                    customerName = customerName,
                    customerPhone = customerPhone,
                    deliveryAddress = deliveryAddress,
                    orderType = orderType,
                    cookingNote = cookingNote,
                    language = language,
                    onCustomerNameChange = onCustomerNameChange,
                    onCustomerPhoneChange = onCustomerPhoneChange,
                    onDeliveryAddressChange = onDeliveryAddressChange,
                    onCookingNoteChange = onCookingNoteChange
                )
            }

            // Coupon Code Card
            item {
                Spacer(modifier = Modifier.height(14.dp))
                CouponCard(
                    couponInput = couponInput,
                    appliedCoupon = appliedCoupon,
                    couponMessage = couponMessage,
                    language = language,
                    onCouponInputChange = { couponInput = it },
                    onApply = {
                        couponMessage = onApplyCoupon(couponInput)
                    },
                    onRemove = {
                        onRemoveCoupon()
                        couponMessage = ""
                    }
                )
            }

            // Payment Mode Selector
            item {
                Spacer(modifier = Modifier.height(14.dp))
                PaymentModeCard(
                    paymentMode = paymentMode,
                    language = language,
                    onSelect = onPaymentModeChange
                )
            }

            // Bill Breakdown
            item {
                Spacer(modifier = Modifier.height(14.dp))
                BillBreakdownCard(
                    subtotal = subtotal,
                    deliveryFee = deliveryFee,
                    discount = discount,
                    grandTotal = grandTotal,
                    orderType = orderType,
                    language = language
                )
            }

            // Place Order Button
            item {
                Spacer(modifier = Modifier.height(18.dp))
                Button(
                    onClick = onPlaceOrder,
                    colors = ButtonDefaults.buttonColors(containerColor = BrandRed),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("confirm_place_order_btn")
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "कुल: ₹$grandTotal",
                                color = BrandGoldLight,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Black
                            )
                            Text(
                                text = if (orderType == "PICKUP") "पिकअप ऑर्डर" else "होम डिलीवरी",
                                color = Color.White.copy(alpha = 0.8f),
                                fontSize = 10.sp
                            )
                        }

                        Text(
                            text = if (language == Language.HINDI) "ऑर्डर कन्फर्म करें (Place Order)" else "Confirm Order",
                            color = Color.White,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                Spacer(modifier = Modifier.height(30.dp))
            }
        }
    }
}

@Composable
private fun EmptyCartView(language: Language, onBackToMenu: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 60.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.momos_king_logo),
            contentDescription = "MOMOS KING",
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = if (language == Language.HINDI) "आपकी थाली (Cart) खाली है!" else "Your Cart is Empty!",
            color = TextPrimary,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = if (language == Language.HINDI)
                "स्वादिष्ट मोमोज, रोल, चाऊमीन या बर्गर ऑर्डर करें."
            else
                "Add your favorite Momos, Rolls, Chowmein & Fast food.",
            color = TextSecondary,
            fontSize = 13.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onBackToMenu,
            colors = ButtonDefaults.buttonColors(containerColor = BrandRed),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                text = if (language == Language.HINDI) "मेनू देखें (Browse Menu)" else "Browse Menu",
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun OrderTypeToggle(
    orderType: String,
    language: Language,
    onSelect: (String) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(BrandDarkCard)
            .border(1.dp, BrandDarkBorder, RoundedCornerShape(12.dp))
            .padding(4.dp)
    ) {
        val isDelivery = orderType == "DELIVERY"
        Surface(
            shape = RoundedCornerShape(10.dp),
            color = if (isDelivery) BrandRed else Color.Transparent,
            modifier = Modifier
                .weight(1f)
                .clickable { onSelect("DELIVERY") }
        ) {
            Row(
                modifier = Modifier.padding(vertical = 10.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.DeliveryDining,
                    contentDescription = null,
                    tint = if (isDelivery) Color.White else TextSecondary,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (language == Language.HINDI) "होम डिलीवरी" else "Delivery",
                    color = if (isDelivery) Color.White else TextSecondary,
                    fontSize = 13.sp,
                    fontWeight = if (isDelivery) FontWeight.Bold else FontWeight.Medium
                )
            }
        }

        val isPickup = orderType == "PICKUP"
        Surface(
            shape = RoundedCornerShape(10.dp),
            color = if (isPickup) BrandGold else Color.Transparent,
            modifier = Modifier
                .weight(1f)
                .clickable { onSelect("PICKUP") }
        ) {
            Row(
                modifier = Modifier.padding(vertical = 10.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Storefront,
                    contentDescription = null,
                    tint = if (isPickup) Color.Black else TextSecondary,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (language == Language.HINDI) "दुकान से पिकअप" else "Takeaway",
                    color = if (isPickup) Color.Black else TextSecondary,
                    fontSize = 13.sp,
                    fontWeight = if (isPickup) FontWeight.Bold else FontWeight.Medium
                )
            }
        }
    }
}

@Composable
private fun CartItemRow(
    item: CartItemEntity,
    language: Language,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = BrandDarkCard),
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, BrandDarkBorder, RoundedCornerShape(12.dp))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                DietaryIndicator(dietType = item.dietType)
                Spacer(modifier = Modifier.width(10.dp))

                Column {
                    Text(
                        text = if (language == Language.HINDI) item.nameHindi else item.nameEnglish,
                        color = TextPrimary,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "पोर्शन: ${item.portionLabel} • ₹${item.unitPrice}",
                        color = TextSecondary,
                        fontSize = 12.sp
                    )
                    if (item.specialNote.isNotBlank()) {
                        Text(
                            text = "नोट: ${item.specialNote}",
                            color = BrandGold,
                            fontSize = 11.sp
                        )
                    }
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                // Stepper
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(BrandDarkSurface)
                        .border(1.dp, BrandDarkBorder, RoundedCornerShape(8.dp))
                        .padding(horizontal = 4.dp, vertical = 2.dp)
                ) {
                    IconButton(onClick = onDecrease, modifier = Modifier.size(28.dp)) {
                        Icon(imageVector = Icons.Default.Remove, contentDescription = "Decrease", tint = BrandGold, modifier = Modifier.size(16.dp))
                    }

                    Text(
                        text = item.quantity.toString(),
                        color = Color.White,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp)
                    )

                    IconButton(onClick = onIncrease, modifier = Modifier.size(28.dp)) {
                        Icon(imageVector = Icons.Default.Add, contentDescription = "Increase", tint = BrandGold, modifier = Modifier.size(16.dp))
                    }
                }

                Spacer(modifier = Modifier.width(10.dp))

                Text(
                    text = "₹${item.totalPrice}",
                    color = BrandGoldLight,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.width(48.dp),
                    textAlign = TextAlign.End
                )
            }
        }
    }
}

@Composable
private fun CustomerDetailsCard(
    customerName: String,
    customerPhone: String,
    deliveryAddress: String,
    orderType: String,
    cookingNote: String,
    language: Language,
    onCustomerNameChange: (String) -> Unit,
    onCustomerPhoneChange: (String) -> Unit,
    onDeliveryAddressChange: (String) -> Unit,
    onCookingNoteChange: (String) -> Unit
) {
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = BrandDarkCard),
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, BrandDarkBorder, RoundedCornerShape(14.dp))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                text = if (language == Language.HINDI) "डिलीवरी व संपर्क विवरण" else "Contact & Delivery Address",
                color = BrandGoldLight,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Name
            OutlinedTextField(
                value = customerName,
                onValueChange = onCustomerNameChange,
                label = { Text(if (language == Language.HINDI) "आपका नाम (Name)" else "Name") },
                leadingIcon = { Icon(Icons.Default.Person, contentDescription = null, tint = BrandGold) },
                singleLine = true,
                shape = RoundedCornerShape(10.dp),
                colors = defaultTextFieldColors(),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Phone
            OutlinedTextField(
                value = customerPhone,
                onValueChange = onCustomerPhoneChange,
                label = { Text(if (language == Language.HINDI) "मोबाइल नंबर (Phone)" else "Phone Number") },
                leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null, tint = BrandGold) },
                singleLine = true,
                shape = RoundedCornerShape(10.dp),
                colors = defaultTextFieldColors(),
                modifier = Modifier.fillMaxWidth()
            )

            if (orderType == "DELIVERY") {
                Spacer(modifier = Modifier.height(8.dp))
                // Address
                OutlinedTextField(
                    value = deliveryAddress,
                    onValueChange = onDeliveryAddressChange,
                    label = { Text(if (language == Language.HINDI) "डिलीवरी पता (Address in Gola Bazar)" else "Delivery Address") },
                    leadingIcon = { Icon(Icons.Default.LocationOn, contentDescription = null, tint = BrandRed) },
                    shape = RoundedCornerShape(10.dp),
                    colors = defaultTextFieldColors(),
                    maxLines = 2,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Special cooking note
            OutlinedTextField(
                value = cookingNote,
                onValueChange = onCookingNoteChange,
                label = { Text(if (language == Language.HINDI) "रसोई के लिए निर्देश (जैसे: तेज मिर्च, ज्यादा मेयो)" else "Special Cooking Note") },
                leadingIcon = { Icon(Icons.Default.Restaurant, contentDescription = null, tint = BrandGold) },
                shape = RoundedCornerShape(10.dp),
                colors = defaultTextFieldColors(),
                maxLines = 2,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun CouponCard(
    couponInput: String,
    appliedCoupon: String,
    couponMessage: String,
    language: Language,
    onCouponInputChange: (String) -> Unit,
    onApply: () -> Unit,
    onRemove: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = BrandDarkCard),
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, BrandDarkBorder, RoundedCornerShape(14.dp))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                text = if (language == Language.HINDI) "कूपन व डिस्काउंट ऑफर" else "Promo & Offers",
                color = BrandGoldLight,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            if (appliedCoupon.isNotEmpty()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(Color(0xFF1B3820))
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Check, contentDescription = null, tint = Color(0xFF4CAF50))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = "कूपन '$appliedCoupon' लागू हुआ!", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    }

                    Text(
                        text = "हटाएं (Remove)",
                        color = BrandRed,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.clickable { onRemove() }
                    )
                }
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = couponInput,
                        onValueChange = onCouponInputChange,
                        placeholder = { Text("कूपन कोड (MOMOSKING)", color = TextMuted, fontSize = 13.sp) },
                        leadingIcon = { Icon(Icons.Default.Discount, contentDescription = null, tint = BrandGold) },
                        shape = RoundedCornerShape(10.dp),
                        colors = defaultTextFieldColors(),
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = onApply,
                        colors = ButtonDefaults.buttonColors(containerColor = BrandGold),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.height(48.dp)
                    ) {
                        Text(text = "लागू करें", color = BrandBlack, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    }
                }
            }

            if (couponMessage.isNotEmpty()) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = couponMessage, color = BrandGold, fontSize = 12.sp)
            }
        }
    }
}

@Composable
private fun PaymentModeCard(
    paymentMode: String,
    language: Language,
    onSelect: (String) -> Unit
) {
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = BrandDarkCard),
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, BrandDarkBorder, RoundedCornerShape(14.dp))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                text = if (language == Language.HINDI) "भुगतान का तरीका (Payment Mode)" else "Payment Method",
                color = BrandGoldLight,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            // COD
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .clickable { onSelect("COD") }
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = paymentMode == "COD",
                    onClick = { onSelect("COD") },
                    colors = RadioButtonDefaults.colors(selectedColor = BrandGold)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (language == Language.HINDI) "कैश ऑन डिलीवरी (Cash on Delivery)" else "Cash on Delivery (COD)",
                    color = TextPrimary,
                    fontSize = 13.sp
                )
            }

            // UPI on Delivery
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .clickable { onSelect("UPI") }
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = paymentMode == "UPI",
                    onClick = { onSelect("UPI") },
                    colors = RadioButtonDefaults.colors(selectedColor = BrandGold)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (language == Language.HINDI) "UPI क्यूआर कोड डिलीवरी पर (GooglePay / PhonePe / Paytm)" else "UPI on Delivery (Scan QR)",
                    color = TextPrimary,
                    fontSize = 13.sp
                )
            }
        }
    }
}

@Composable
private fun BillBreakdownCard(
    subtotal: Int,
    deliveryFee: Int,
    discount: Int,
    grandTotal: Int,
    orderType: String,
    language: Language
) {
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = BrandDarkCard),
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, BrandDarkBorder, RoundedCornerShape(14.dp))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                text = if (language == Language.HINDI) "बिल का विवरण (Bill Details)" else "Bill Details",
                color = BrandGoldLight,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(10.dp))

            BillRow(label = if (language == Language.HINDI) "आइटम का कुल मूल्य" else "Item Total", value = "₹$subtotal")

            if (orderType == "DELIVERY") {
                BillRow(
                    label = if (language == Language.HINDI) "डिलीवरी शुल्क" else "Delivery Fee",
                    value = if (deliveryFee == 0) "मुफ्त (FREE)" else "₹$deliveryFee",
                    isGreen = deliveryFee == 0
                )
            }

            if (discount > 0) {
                BillRow(
                    label = if (language == Language.HINDI) "कूपन डिस्काउंट" else "Coupon Discount",
                    value = "- ₹$discount",
                    isGreen = true
                )
            }

            HorizontalDivider(color = BrandDarkBorder, modifier = Modifier.padding(vertical = 8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (language == Language.HINDI) "कुल देय राशि (Grand Total)" else "To Pay",
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "₹$grandTotal",
                    color = BrandGoldLight,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Black
                )
            }
        }
    }
}

@Composable
private fun BillRow(label: String, value: String, isGreen: Boolean = false) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = label, color = TextSecondary, fontSize = 13.sp)
        Text(
            text = value,
            color = if (isGreen) Color(0xFF4CAF50) else Color.White,
            fontSize = 13.sp,
            fontWeight = if (isGreen) FontWeight.Bold else FontWeight.Medium
        )
    }
}

@Composable
private fun defaultTextFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedContainerColor = BrandDarkSurface,
    unfocusedContainerColor = BrandDarkSurface,
    focusedBorderColor = BrandGold,
    unfocusedBorderColor = BrandDarkBorder,
    focusedTextColor = TextPrimary,
    unfocusedTextColor = TextPrimary,
    focusedLabelColor = BrandGold,
    unfocusedLabelColor = TextSecondary
)
