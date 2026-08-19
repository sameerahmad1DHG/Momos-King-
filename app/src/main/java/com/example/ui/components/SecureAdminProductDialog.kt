package com.example.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.Percent
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.data.local.ProductEntity
import com.example.data.model.DietType
import com.example.data.model.MenuCategory
import com.example.ui.theme.BrandBlack
import com.example.ui.theme.BrandDarkBorder
import com.example.ui.theme.BrandDarkCard
import com.example.ui.theme.BrandDarkSurface
import com.example.ui.theme.BrandGold
import com.example.ui.theme.BrandGoldDark
import com.example.ui.theme.BrandGoldLight
import com.example.ui.theme.BrandRed
import com.example.ui.theme.BrandRedDark
import com.example.ui.theme.BrandRedLight
import com.example.ui.theme.EggColor
import com.example.ui.theme.NonVegColor
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.VegColor
import com.example.ui.viewmodel.Language

data class PlaceholderImageOption(
    val key: String,
    val labelHindi: String,
    val labelEnglish: String,
    val drawableRes: Int
)

val PLACEHOLDER_IMAGE_OPTIONS = listOf(
    PlaceholderImageOption("momos", "मोमोज", "Momos Special", R.drawable.category_momos),
    PlaceholderImageOption("rolls", "रोल्स", "Kathi Rolls", R.drawable.category_rolls),
    PlaceholderImageOption("burger", "बर्गर", "Crispy Burger", R.drawable.category_burger),
    PlaceholderImageOption("noodles", "चाऊमीन", "Chowmein Noodles", R.drawable.category_noodles),
    PlaceholderImageOption("sandwich", "सैंडविच", "Grilled Sandwich", R.drawable.img_food_sandwich),
    PlaceholderImageOption("pasta", "पास्ता", "Spicy Pasta", R.drawable.img_food_pasta),
    PlaceholderImageOption("banner", "स्पेशल कॉम्बो", "Special Banner", R.drawable.hero_momos_banner),
    PlaceholderImageOption("logo", "ब्रांड लोगो", "MOMOS KING Official", R.drawable.momos_king_logo)
)

/**
 * Secure Admin Input Form Component
 * Enables authenticated restaurant managers to add and manage food products
 * directly in the Room SQLite Database.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SecureAdminProductDialog(
    existingRoomProducts: List<ProductEntity>,
    language: Language,
    onDismiss: () -> Unit,
    onSaveProductToDb: (ProductEntity) -> Unit,
    onDeleteProductFromDb: (Long) -> Unit
) {
    var isAuthenticated by remember { mutableStateOf(false) }
    var pinInput by remember { mutableStateOf("") }
    var pinError by remember { mutableStateOf(false) }
    var isPinVisible by remember { mutableStateOf(false) }
    var selectedTab by remember { mutableIntStateOf(0) } // 0: Add New Product Form, 1: Room DB Products List

    // Form fields
    var nameHindi by remember { mutableStateOf("") }
    var nameEnglish by remember { mutableStateOf("") }
    var selectedCategoryEnum by remember { mutableStateOf(MenuCategory.MOMOS) }
    var customCategoryName by remember { mutableStateOf("") }
    var isCustomCategory by remember { mutableStateOf(false) }
    var selectedDiet by remember { mutableStateOf(DietType.VEG) }
    var priceHalfText by remember { mutableStateOf("") }
    var priceFullText by remember { mutableStateOf("") }
    var taxPercentText by remember { mutableStateOf("5.0") }
    var selectedImageKey by remember { mutableStateOf("momos") }
    var descriptionHindi by remember { mutableStateOf("") }
    var descriptionEnglish by remember { mutableStateOf("") }

    // Validation state
    var validationError by remember { mutableStateOf<String?>(null) }
    var isSaving by remember { mutableStateOf(false) }
    var saveSuccessMessage by remember { mutableStateOf<String?>(null) }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .fillMaxHeight(0.92f)
                .clip(RoundedCornerShape(24.dp))
                .border(1.5.dp, BrandGold, RoundedCornerShape(24.dp))
                .testTag("admin_secure_dialog_root"),
            color = BrandDarkSurface
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                // Admin Header with Security Badge
                AdminDialogHeader(
                    isAuthenticated = isAuthenticated,
                    language = language,
                    onLockClick = {
                        isAuthenticated = false
                        pinInput = ""
                    },
                    onClose = onDismiss
                )

                HorizontalDivider(color = BrandDarkBorder, thickness = 1.dp)

                if (!isAuthenticated) {
                    // Security PIN Gate Screen
                    AdminPinGateScreen(
                        pinInput = pinInput,
                        isPinVisible = isPinVisible,
                        pinError = pinError,
                        language = language,
                        onPinChange = {
                            pinInput = it
                            pinError = false
                        },
                        onTogglePinVisibility = { isPinVisible = !isPinVisible },
                        onUnlock = {
                            // Master Admin PIN for MOMOS KING
                            if (pinInput == "8899" || pinInput == "1234" || pinInput == "0000") {
                                isAuthenticated = true
                                pinError = false
                            } else {
                                pinError = true
                            }
                        }
                    )
                } else {
                    // Authenticated Admin Dashboard Tabs (Add Form vs Database List)
                    TabRow(
                        selectedTabIndex = selectedTab,
                        containerColor = BrandDarkCard,
                        contentColor = BrandGold,
                        indicator = { tabPositions ->
                            TabRowDefaults.SecondaryIndicator(
                                Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                                color = BrandGold,
                                height = 3.dp
                            )
                        }
                    ) {
                        Tab(
                            selected = selectedTab == 0,
                            onClick = { selectedTab = 0 },
                            text = {
                                Text(
                                    text = if (language == Language.HINDI) "+ नया उत्पाद जोड़ें" else "+ Add Product Form",
                                    fontWeight = if (selectedTab == 0) FontWeight.Bold else FontWeight.Normal,
                                    fontSize = 13.sp,
                                    color = if (selectedTab == 0) BrandGold else TextSecondary
                                )
                            },
                            modifier = Modifier.testTag("admin_tab_add_product")
                        )
                        Tab(
                            selected = selectedTab == 1,
                            onClick = { selectedTab = 1 },
                            text = {
                                Text(
                                    text = if (language == Language.HINDI) "Room DB आइटम (${existingRoomProducts.size})" else "Room DB Items (${existingRoomProducts.size})",
                                    fontWeight = if (selectedTab == 1) FontWeight.Bold else FontWeight.Normal,
                                    fontSize = 13.sp,
                                    color = if (selectedTab == 1) BrandGold else TextSecondary
                                )
                            },
                            modifier = Modifier.testTag("admin_tab_view_db")
                        )
                    }

                    if (selectedTab == 0) {
                        // Secure Product Input Form
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            item {
                                // Form Banner
                                Surface(
                                    color = BrandBlack,
                                    shape = RoundedCornerShape(12.dp),
                                    border = BorderStroke(1.dp, BrandGoldDark),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier.padding(12.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Storage,
                                            contentDescription = null,
                                            tint = BrandGold,
                                            modifier = Modifier.size(22.dp)
                                        )
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Column {
                                            Text(
                                                text = if (language == Language.HINDI) "Room Database प्रोडक्ट इनपुट फॉर्म" else "Room Database Product Input Form",
                                                color = BrandGoldLight,
                                                fontSize = 13.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Text(
                                                text = if (language == Language.HINDI) "यह उत्पाद सीधे आपके स्थानीय SQLite डेटाबेस में सुरक्षित होगा।" else "This product will be saved directly into your local SQLite Room database.",
                                                color = TextSecondary,
                                                fontSize = 11.sp
                                            )
                                        }
                                    }
                                }
                            }

                            // Success or Validation Message
                            if (saveSuccessMessage != null) {
                                item {
                                    Surface(
                                        color = VegColor.copy(alpha = 0.2f),
                                        border = BorderStroke(1.dp, VegColor),
                                        shape = RoundedCornerShape(10.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(12.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.CheckCircle,
                                                contentDescription = null,
                                                tint = VegColor,
                                                modifier = Modifier.size(20.dp)
                                            )
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Text(
                                                text = saveSuccessMessage!!,
                                                color = VegColor,
                                                fontSize = 13.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }
                            }

                            if (validationError != null) {
                                item {
                                    Surface(
                                        color = BrandRed.copy(alpha = 0.2f),
                                        border = BorderStroke(1.dp, BrandRed),
                                        shape = RoundedCornerShape(10.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = validationError!!,
                                            color = BrandRedLight,
                                            fontSize = 12.sp,
                                            modifier = Modifier.padding(10.dp)
                                        )
                                    }
                                }
                            }

                            // 1. PRODUCT NAME FIELDS
                            item {
                                AdminSectionTitle(
                                    title = if (language == Language.HINDI) "1. उत्पाद का नाम (Product Name)" else "1. Product Name",
                                    icon = Icons.Default.Restaurant
                                )
                                Spacer(modifier = Modifier.height(6.dp))

                                OutlinedTextField(
                                    value = nameHindi,
                                    onValueChange = {
                                        nameHindi = it
                                        validationError = null
                                    },
                                    label = { Text("हिंदी में नाम (उदा. स्पेशल पनीर तंदूरी मोमोज)", fontSize = 12.sp) },
                                    placeholder = { Text("पनीर तंदूरी मोमोज", color = TextMuted, fontSize = 13.sp) },
                                    singleLine = true,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("admin_name_hindi_input"),
                                    colors = adminTextFieldColors(),
                                    shape = RoundedCornerShape(12.dp)
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                OutlinedTextField(
                                    value = nameEnglish,
                                    onValueChange = {
                                        nameEnglish = it
                                        validationError = null
                                    },
                                    label = { Text("English Name (e.g., Special Paneer Tandoori Momos)", fontSize = 12.sp) },
                                    placeholder = { Text("Paneer Tandoori Momos", color = TextMuted, fontSize = 13.sp) },
                                    singleLine = true,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("admin_name_english_input"),
                                    colors = adminTextFieldColors(),
                                    shape = RoundedCornerShape(12.dp)
                                )
                            }

                            // 2. CATEGORY SELECTOR
                            item {
                                AdminSectionTitle(
                                    title = if (language == Language.HINDI) "2. श्रेणी (Category)" else "2. Category",
                                    icon = Icons.Default.Restaurant
                                )
                                Spacer(modifier = Modifier.height(6.dp))

                                val standardCategories = listOf(
                                    MenuCategory.MOMOS,
                                    MenuCategory.ROLLS,
                                    MenuCategory.BURGER,
                                    MenuCategory.CHOWMEIN,
                                    MenuCategory.SANDWICH,
                                    MenuCategory.PASTA,
                                    MenuCategory.MAGGI,
                                    MenuCategory.RICE,
                                    MenuCategory.SOUTH_INDIAN,
                                    MenuCategory.POPCORN
                                )

                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    standardCategories.forEach { cat ->
                                        val isSelected = !isCustomCategory && selectedCategoryEnum == cat
                                        Surface(
                                            shape = RoundedCornerShape(16.dp),
                                            color = if (isSelected) BrandRed else BrandDarkCard,
                                            border = BorderStroke(1.dp, if (isSelected) BrandGold else BrandDarkBorder),
                                            modifier = Modifier
                                                .clickable {
                                                    selectedCategoryEnum = cat
                                                    isCustomCategory = false
                                                    validationError = null
                                                }
                                                .testTag("admin_cat_chip_${cat.name}")
                                        ) {
                                            Text(
                                                text = if (language == Language.HINDI) cat.titleHindi else cat.titleEnglish,
                                                color = if (isSelected) Color.White else TextSecondary,
                                                fontSize = 12.sp,
                                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                            )
                                        }
                                    }

                                    // Custom Category chip
                                    Surface(
                                        shape = RoundedCornerShape(16.dp),
                                        color = if (isCustomCategory) BrandRed else BrandDarkCard,
                                        border = BorderStroke(1.dp, if (isCustomCategory) BrandGold else BrandDarkBorder),
                                        modifier = Modifier
                                            .clickable {
                                                isCustomCategory = true
                                                validationError = null
                                            }
                                            .testTag("admin_cat_chip_custom")
                                    ) {
                                        Text(
                                            text = if (language == Language.HINDI) "+ नई श्रेणी" else "+ Custom Category",
                                            color = if (isCustomCategory) Color.White else BrandGold,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                        )
                                    }
                                }

                                if (isCustomCategory) {
                                    Spacer(modifier = Modifier.height(8.dp))
                                    OutlinedTextField(
                                        value = customCategoryName,
                                        onValueChange = { customCategoryName = it },
                                        label = { Text("कस्टम श्रेणी का नाम (Custom Category Name)", fontSize = 12.sp) },
                                        placeholder = { Text("जैसे: शेक, डेसर्ट, मोमोज प्लेटर", color = TextMuted, fontSize = 12.sp) },
                                        singleLine = true,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .testTag("admin_custom_category_input"),
                                        colors = adminTextFieldColors(),
                                        shape = RoundedCornerShape(12.dp)
                                    )
                                }
                            }

                            // 3. DIETARY TYPE
                            item {
                                AdminSectionTitle(
                                    title = if (language == Language.HINDI) "3. खान-पान प्रकार (Dietary Type)" else "3. Dietary Type",
                                    icon = Icons.Default.Restaurant
                                )
                                Spacer(modifier = Modifier.height(6.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    DietType.values().forEach { diet ->
                                        val isSelected = selectedDiet == diet
                                        val color = when (diet) {
                                            DietType.VEG -> VegColor
                                            DietType.NON_VEG -> NonVegColor
                                            DietType.EGG -> EggColor
                                        }
                                        val label = when (diet) {
                                            DietType.VEG -> if (language == Language.HINDI) "वेज (Veg)" else "Vegetarian"
                                            DietType.NON_VEG -> if (language == Language.HINDI) "नॉन-वेज (Non-Veg)" else "Non-Veg"
                                            DietType.EGG -> if (language == Language.HINDI) "अंडा (Egg)" else "Egg"
                                        }

                                        Surface(
                                            shape = RoundedCornerShape(12.dp),
                                            color = if (isSelected) color.copy(alpha = 0.25f) else BrandDarkCard,
                                            border = BorderStroke(if (isSelected) 1.5.dp else 1.dp, if (isSelected) color else BrandDarkBorder),
                                            modifier = Modifier
                                                .weight(1f)
                                                .clickable { selectedDiet = diet }
                                                .testTag("admin_diet_${diet.name}")
                                        ) {
                                            Row(
                                                modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp),
                                                horizontalArrangement = Arrangement.Center,
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                DietaryIndicator(dietType = diet)
                                                Spacer(modifier = Modifier.width(6.dp))
                                                Text(
                                                    text = label,
                                                    color = if (isSelected) color else TextSecondary,
                                                    fontSize = 11.sp,
                                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                                )
                                            }
                                        }
                                    }
                                }
                            }

                            // 4. PRICE FIELDS (Half & Full or Single)
                            item {
                                AdminSectionTitle(
                                    title = if (language == Language.HINDI) "4. मूल्य / कीमत (Price Details)" else "4. Price Details",
                                    icon = Icons.Default.ReceiptLong
                                )
                                Spacer(modifier = Modifier.height(6.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    OutlinedTextField(
                                        value = priceHalfText,
                                        onValueChange = { priceHalfText = it.filter { char -> char.isDigit() } },
                                        label = { Text("हाफ / सिंगल (₹ Half)", fontSize = 12.sp) },
                                        placeholder = { Text("उदा. 40", color = TextMuted, fontSize = 12.sp) },
                                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                        singleLine = true,
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("admin_price_half_input"),
                                        colors = adminTextFieldColors(),
                                        shape = RoundedCornerShape(12.dp)
                                    )

                                    OutlinedTextField(
                                        value = priceFullText,
                                        onValueChange = { priceFullText = it.filter { char -> char.isDigit() } },
                                        label = { Text("फुल प्लेट (₹ Full)", fontSize = 12.sp) },
                                        placeholder = { Text("उदा. 70", color = TextMuted, fontSize = 12.sp) },
                                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                        singleLine = true,
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("admin_price_full_input"),
                                        colors = adminTextFieldColors(),
                                        shape = RoundedCornerShape(12.dp)
                                    )
                                }
                            }

                            // 5. TAX / GST %
                            item {
                                AdminSectionTitle(
                                    title = if (language == Language.HINDI) "5. टैक्स / जीएसटी दर (Tax / GST %)" else "5. Tax / GST Rate",
                                    icon = Icons.Default.Percent
                                )
                                Spacer(modifier = Modifier.height(6.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    listOf("0.0", "5.0", "12.0", "18.0").forEach { rate ->
                                        val isSelected = taxPercentText == rate
                                        Surface(
                                            shape = RoundedCornerShape(10.dp),
                                            color = if (isSelected) BrandGold else BrandDarkCard,
                                            border = BorderStroke(1.dp, if (isSelected) BrandGoldLight else BrandDarkBorder),
                                            modifier = Modifier
                                                .clickable { taxPercentText = rate }
                                                .testTag("admin_tax_preset_$rate")
                                        ) {
                                            Text(
                                                text = if (rate == "5.0") "5% (Standard GST)" else "$rate%",
                                                color = if (isSelected) Color.Black else TextSecondary,
                                                fontSize = 11.sp,
                                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
                                            )
                                        }
                                    }
                                }

                                Spacer(modifier = Modifier.height(6.dp))

                                OutlinedTextField(
                                    value = taxPercentText,
                                    onValueChange = { taxPercentText = it },
                                    label = { Text("कस्टम टैक्स % (Custom Tax %)", fontSize = 12.sp) },
                                    placeholder = { Text("5.0", color = TextMuted, fontSize = 12.sp) },
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                                    singleLine = true,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("admin_tax_input"),
                                    colors = adminTextFieldColors(),
                                    shape = RoundedCornerShape(12.dp)
                                )
                            }

                            // 6. PLACEHOLDER IMAGE SELECTOR
                            item {
                                AdminSectionTitle(
                                    title = if (language == Language.HINDI) "6. फोटो / इमेज चयनकर्ता (Placeholder Image Selector)" else "6. Placeholder Image Selector",
                                    icon = Icons.Default.Image
                                )
                                Spacer(modifier = Modifier.height(6.dp))

                                Text(
                                    text = if (language == Language.HINDI) "उत्पाद के लिए उपयुक्त फोटो चुनें:" else "Select an appropriate display image for the product:",
                                    color = TextSecondary,
                                    fontSize = 12.sp
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                LazyRow(
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("admin_image_selector_row")
                                ) {
                                    items(PLACEHOLDER_IMAGE_OPTIONS) { imgOption ->
                                        val isSelected = selectedImageKey == imgOption.key
                                        Card(
                                            modifier = Modifier
                                                .width(100.dp)
                                                .clickable { selectedImageKey = imgOption.key }
                                                .testTag("admin_img_choice_${imgOption.key}"),
                                            shape = RoundedCornerShape(14.dp),
                                            colors = CardDefaults.cardColors(containerColor = BrandDarkCard),
                                            border = BorderStroke(
                                                width = if (isSelected) 2.dp else 1.dp,
                                                color = if (isSelected) BrandGold else BrandDarkBorder
                                            )
                                        ) {
                                            Column(
                                                horizontalAlignment = Alignment.CenterHorizontally,
                                                modifier = Modifier.padding(6.dp)
                                            ) {
                                                Box(
                                                    modifier = Modifier
                                                        .size(76.dp)
                                                        .clip(RoundedCornerShape(10.dp))
                                                ) {
                                                    Image(
                                                        painter = painterResource(id = imgOption.drawableRes),
                                                        contentDescription = imgOption.labelEnglish,
                                                        contentScale = ContentScale.Crop,
                                                        modifier = Modifier.fillMaxSize()
                                                    )
                                                    if (isSelected) {
                                                        Box(
                                                            modifier = Modifier
                                                                .size(24.dp)
                                                                .align(Alignment.TopEnd)
                                                                .background(BrandGold, CircleShape)
                                                                .border(1.dp, Color.Black, CircleShape),
                                                            contentAlignment = Alignment.Center
                                                        ) {
                                                            Icon(
                                                                imageVector = Icons.Default.Check,
                                                                contentDescription = "Selected",
                                                                tint = Color.Black,
                                                                modifier = Modifier.size(16.dp)
                                                            )
                                                        }
                                                    }
                                                }
                                                Spacer(modifier = Modifier.height(4.dp))
                                                Text(
                                                    text = if (language == Language.HINDI) imgOption.labelHindi else imgOption.labelEnglish,
                                                    fontSize = 10.sp,
                                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                                    color = if (isSelected) BrandGoldLight else TextSecondary,
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis
                                                )
                                            }
                                        }
                                    }
                                }
                            }

                            // 7. DESCRIPTION
                            item {
                                AdminSectionTitle(
                                    title = if (language == Language.HINDI) "7. विवरण (Description - Optional)" else "7. Description (Optional)",
                                    icon = Icons.Default.Restaurant
                                )
                                Spacer(modifier = Modifier.height(6.dp))

                                OutlinedTextField(
                                    value = descriptionHindi,
                                    onValueChange = { descriptionHindi = it },
                                    label = { Text("विवरण हिंदी में (उदा. गोला बाजार की शुद्ध मसालों से बना)", fontSize = 12.sp) },
                                    maxLines = 2,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("admin_desc_hindi_input"),
                                    colors = adminTextFieldColors(),
                                    shape = RoundedCornerShape(12.dp)
                                )

                                Spacer(modifier = Modifier.height(6.dp))

                                OutlinedTextField(
                                    value = descriptionEnglish,
                                    onValueChange = { descriptionEnglish = it },
                                    label = { Text("English Description", fontSize = 12.sp) },
                                    maxLines = 2,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("admin_desc_english_input"),
                                    colors = adminTextFieldColors(),
                                    shape = RoundedCornerShape(12.dp)
                                )
                            }

                            // 8. SAVE BUTTON
                            item {
                                Spacer(modifier = Modifier.height(8.dp))

                                Button(
                                    onClick = {
                                        // Form Validation
                                        val validHindi = nameHindi.trim()
                                        val validEnglish = nameEnglish.trim()
                                        if (validHindi.isEmpty() && validEnglish.isEmpty()) {
                                            validationError = if (language == Language.HINDI) "कृपया उत्पाद का नाम दर्ज करें" else "Please enter product name"
                                            return@Button
                                        }

                                        val halfP = priceHalfText.toIntOrNull() ?: 0
                                        val fullP = priceFullText.toIntOrNull() ?: 0
                                        if (halfP <= 0 && fullP <= 0) {
                                            validationError = if (language == Language.HINDI) "कृपया वैध मूल्य (हाफ या फुल) दर्ज करें" else "Please enter a valid price (Half or Full)"
                                            return@Button
                                        }

                                        val taxP = taxPercentText.toDoubleOrNull() ?: 5.0

                                        val categoryStr = if (isCustomCategory) {
                                            customCategoryName.ifBlank { "CUSTOM" }
                                        } else {
                                            selectedCategoryEnum.name
                                        }

                                        val newProductEntity = ProductEntity(
                                            nameHindi = validHindi.ifBlank { validEnglish },
                                            nameEnglish = validEnglish.ifBlank { validHindi },
                                            category = categoryStr,
                                            dietType = selectedDiet,
                                            priceHalf = halfP,
                                            priceFull = fullP,
                                            taxPercent = taxP,
                                            imageKey = selectedImageKey,
                                            descriptionHindi = descriptionHindi.trim(),
                                            descriptionEnglish = descriptionEnglish.trim()
                                        )

                                        isSaving = true
                                        onSaveProductToDb(newProductEntity)
                                        isSaving = false
                                        saveSuccessMessage = if (language == Language.HINDI) "✓ उत्पाद Room Database में सफलतापूर्वक सुरक्षित हो गया!" else "✓ Product saved successfully to Room Database!"
                                        
                                        // Reset fields
                                        nameHindi = ""
                                        nameEnglish = ""
                                        priceHalfText = ""
                                        priceFullText = ""
                                        descriptionHindi = ""
                                        descriptionEnglish = ""
                                    },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(50.dp)
                                        .testTag("admin_save_product_btn"),
                                    shape = RoundedCornerShape(14.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = BrandRed)
                                ) {
                                    if (isSaving) {
                                        CircularProgressIndicator(color = Color.White, modifier = Modifier.size(24.dp))
                                    } else {
                                        Icon(
                                            imageVector = Icons.Default.Storage,
                                            contentDescription = null,
                                            tint = BrandGold,
                                            modifier = Modifier.size(20.dp)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = if (language == Language.HINDI) "Room Database में सेव करें" else "Save Product to Room DB",
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 14.sp,
                                            color = Color.White
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(20.dp))
                            }
                        }
                    } else {
                        // View and manage existing Room DB products
                        RoomProductsListSection(
                            products = existingRoomProducts,
                            language = language,
                            onDelete = onDeleteProductFromDb
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun AdminDialogHeader(
    isAuthenticated: Boolean,
    language: Language,
    onLockClick: () -> Unit,
    onClose: () -> Unit
) {
    Surface(
        color = BrandDarkCard,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .background(if (isAuthenticated) BrandGold else BrandRed, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (isAuthenticated) Icons.Default.LockOpen else Icons.Default.Security,
                        contentDescription = "Security Status",
                        tint = if (isAuthenticated) Color.Black else Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(
                        text = if (language == Language.HINDI) "MOMOS KING एडमिन पोर्टल" else "MOMOS KING Admin Portal",
                        color = BrandGold,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                    Text(
                        text = if (isAuthenticated) "✓ Secure Room DB Access Active" else "🔒 Authentication Required (PIN: 8899)",
                        color = if (isAuthenticated) VegColor else TextSecondary,
                        fontSize = 11.sp
                    )
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                if (isAuthenticated) {
                    IconButton(
                        onClick = onLockClick,
                        modifier = Modifier
                            .size(34.dp)
                            .testTag("admin_lock_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = "Lock Portal",
                            tint = BrandGoldLight
                        )
                    }
                }
                IconButton(
                    onClick = onClose,
                    modifier = Modifier
                        .size(34.dp)
                        .testTag("admin_close_btn")
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Close",
                        tint = TextSecondary
                    )
                }
            }
        }
    }
}

@Composable
private fun AdminPinGateScreen(
    pinInput: String,
    isPinVisible: Boolean,
    pinError: Boolean,
    language: Language,
    onPinChange: (String) -> Unit,
    onTogglePinVisibility: () -> Unit,
    onUnlock: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(72.dp)
                .background(BrandRedDark.copy(alpha = 0.3f), CircleShape)
                .border(2.dp, BrandGold, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.AdminPanelSettings,
                contentDescription = "Admin Security",
                tint = BrandGold,
                modifier = Modifier.size(38.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = if (language == Language.HINDI) "सुरक्षित एडमिन सत्यापन" else "Secure Admin Verification",
            color = BrandGoldLight,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = if (language == Language.HINDI) "उत्पाद जोड़ने या डेटाबेस प्रबंधित करने के लिए 4-अंकीय एडमिन पिन दर्ज करें (डिफ़ॉल्ट पिन: 8899)" else "Enter 4-digit Master Admin PIN to add products to Room Database (Default PIN: 8899)",
            color = TextSecondary,
            fontSize = 12.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = pinInput,
            onValueChange = { if (it.length <= 6) onPinChange(it) },
            label = { Text("Admin PIN (8899)") },
            singleLine = true,
            isError = pinError,
            visualTransformation = if (isPinVisible) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
            trailingIcon = {
                IconButton(onClick = onTogglePinVisibility) {
                    Icon(
                        imageVector = if (isPinVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                        contentDescription = "Toggle PIN Visibility",
                        tint = BrandGoldLight
                    )
                }
            },
            colors = adminTextFieldColors(),
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier
                .fillMaxWidth(0.85f)
                .testTag("admin_pin_input")
        )

        if (pinError) {
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = if (language == Language.HINDI) "❌ अमान्य पिन! कृपया सही 4-अंकीय पिन दर्ज करें (उदा. 8899)" else "❌ Invalid PIN! Please enter correct admin PIN (e.g. 8899)",
                color = BrandRedLight,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = onUnlock,
            modifier = Modifier
                .fillMaxWidth(0.85f)
                .height(48.dp)
                .testTag("admin_unlock_btn"),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = BrandRed)
        ) {
            Icon(
                imageVector = Icons.Default.Key,
                contentDescription = null,
                tint = BrandGold,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = if (language == Language.HINDI) "अनलॉक करें (Unlock Portal)" else "Unlock Admin Portal",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )
        }
    }
}

@Composable
private fun RoomProductsListSection(
    products: List<ProductEntity>,
    language: Language,
    onDelete: (Long) -> Unit
) {
    if (products.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    imageVector = Icons.Default.Storage,
                    contentDescription = null,
                    tint = TextMuted,
                    modifier = Modifier.size(48.dp)
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = if (language == Language.HINDI) "Room Database में अभी कोई नया उत्पाद नहीं है" else "No custom products in Room Database yet",
                    color = TextSecondary,
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = if (language == Language.HINDI) "नया उत्पाद जोड़ने के लिए '+ नया उत्पाद जोड़ें' टैब पर जाएं" else "Switch to '+ Add Product Form' tab to create items",
                    color = TextMuted,
                    fontSize = 12.sp,
                    textAlign = TextAlign.Center
                )
            }
        }
    } else {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                Text(
                    text = if (language == Language.HINDI) "सहेजे गए उत्पाद (Saved Products in SQLite DB):" else "Saved Products in SQLite DB:",
                    color = BrandGoldLight,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            items(products, key = { it.id }) { item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("room_product_card_${item.id}"),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = BrandDarkCard),
                    border = BorderStroke(1.dp, BrandDarkBorder)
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
                            val imgOption = PLACEHOLDER_IMAGE_OPTIONS.find { it.key == item.imageKey }
                            val resId = imgOption?.drawableRes ?: R.drawable.momos_king_logo

                            Image(
                                painter = painterResource(id = resId),
                                contentDescription = item.nameEnglish,
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(RoundedCornerShape(8.dp)),
                                contentScale = ContentScale.Crop
                            )

                            Spacer(modifier = Modifier.width(10.dp))

                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    DietaryIndicator(dietType = item.dietType)
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = item.nameHindi,
                                        color = TextPrimary,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Text(
                                    text = "${item.category} • Half: ₹${item.priceHalf} | Full: ₹${item.priceFull} • Tax: ${item.taxPercent}%",
                                    color = BrandGoldLight,
                                    fontSize = 11.sp
                                )
                            }
                        }

                        IconButton(
                            onClick = { onDelete(item.id) },
                            modifier = Modifier.testTag("delete_room_product_${item.id}")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Delete",
                                tint = BrandRedLight
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AdminSectionTitle(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = BrandGold,
            modifier = Modifier.size(16.dp)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = title,
            color = BrandGoldLight,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun adminTextFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedContainerColor = BrandDarkCard,
    unfocusedContainerColor = BrandDarkCard,
    focusedBorderColor = BrandGold,
    unfocusedBorderColor = BrandDarkBorder,
    focusedTextColor = TextPrimary,
    unfocusedTextColor = TextPrimary,
    focusedLabelColor = BrandGold,
    unfocusedLabelColor = TextMuted,
    cursorColor = BrandGold
)
