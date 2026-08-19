package com.example.ui.components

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
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Percent
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.data.model.DietType
import com.example.data.model.MenuCategory
import com.example.data.model.MenuItem
import com.example.data.model.PortionPrice
import com.example.data.model.PortionType
import com.example.ui.theme.BrandDarkBorder
import com.example.ui.theme.BrandDarkCard
import com.example.ui.theme.BrandDarkSurface
import com.example.ui.theme.BrandGold
import com.example.ui.theme.BrandGoldDark
import com.example.ui.theme.BrandGoldLight
import com.example.ui.theme.BrandRed
import com.example.ui.theme.BrandRedLight
import com.example.ui.theme.EggColor
import com.example.ui.theme.NonVegColor
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.VegColor
import com.example.ui.viewmodel.Language
import java.util.UUID

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AddProductDialog(
    availableCategories: List<MenuCategory>,
    language: Language,
    onDismiss: () -> Unit,
    onProductAdded: (MenuItem) -> Unit
) {
    var nameHindi by remember { mutableStateOf("") }
    var nameEnglish by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf(MenuCategory.MOMOS) }
    var customCategoryName by remember { mutableStateOf("") }
    var isNewCategoryMode by remember { mutableStateOf(false) }
    var selectedDiet by remember { mutableStateOf(DietType.VEG) }

    // Pricing
    var halfPriceText by remember { mutableStateOf("30") }
    var fullPriceText by remember { mutableStateOf("60") }
    var standardPriceText by remember { mutableStateOf("50") }
    var hasHalfFull by remember { mutableStateOf(true) }

    // Tax
    var taxRateText by remember { mutableStateOf("5.0") }

    // Image Selection
    val presetImages = listOf(
        Pair("Momos", R.drawable.category_momos),
        Pair("Rolls", R.drawable.category_rolls),
        Pair("Burger", R.drawable.category_burger),
        Pair("Noodles", R.drawable.category_noodles),
        Pair("Official Logo", R.drawable.momos_king_logo)
    )
    var selectedImageIndex by remember { mutableIntStateOf(0) }

    var descriptionHindi by remember { mutableStateOf("") }
    var descriptionEnglish by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = BrandDarkSurface),
            border = androidx.compose.foundation.BorderStroke(1.dp, BrandGoldDark),
            modifier = Modifier
                .fillMaxWidth(0.94f)
                .heightIn(max = 680.dp)
                .testTag("add_product_dialog")
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp)
            ) {
                // Dialog Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(BrandRed),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = if (language == Language.HINDI) "नया प्रोडक्ट / आइटम जोड़ें" else "Add New Food Item",
                                color = BrandGoldLight,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (language == Language.HINDI) "मेनू में नया व्यंजन व कैटेगरी जोड़ें" else "Add item with photo, price & tax",
                                color = TextSecondary,
                                fontSize = 11.sp
                            )
                        }
                    }

                    IconButton(onClick = onDismiss) {
                        Icon(imageVector = Icons.Default.Close, contentDescription = "Close", tint = TextSecondary)
                    }
                }

                HorizontalDivider(color = BrandDarkBorder, modifier = Modifier.padding(vertical = 8.dp))

                // Scrollable Form Content
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                ) {
                    // 1. Item Names (Hindi & English)
                    Text(
                        text = if (language == Language.HINDI) "आइटम का नाम (Item Name)" else "Item Name",
                        color = BrandGold,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))

                    OutlinedTextField(
                        value = nameHindi,
                        onValueChange = { nameHindi = it },
                        label = { Text("हिंदी नाम (उदा. स्पेशल पनीर मोमोज)") },
                        singleLine = true,
                        shape = RoundedCornerShape(10.dp),
                        colors = outlinedFieldColors(),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = nameEnglish,
                        onValueChange = { nameEnglish = it },
                        label = { Text("English Name (e.g., Special Paneer Momos)") },
                        singleLine = true,
                        shape = RoundedCornerShape(10.dp),
                        colors = outlinedFieldColors(),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    // 2. Category Selection & Add Custom Category
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (language == Language.HINDI) "कैटेगरी चुनें / नई जोड़ें" else "Category & New Category",
                            color = BrandGold,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = if (isNewCategoryMode) (if (language == Language.HINDI) "मौजूदा चुनें" else "Pick Existing") else (if (language == Language.HINDI) "+ नई कैटेगरी" else "+ New Category"),
                            color = BrandRedLight,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.clickable { isNewCategoryMode = !isNewCategoryMode }
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    if (isNewCategoryMode) {
                        OutlinedTextField(
                            value = customCategoryName,
                            onValueChange = { customCategoryName = it },
                            label = { Text(if (language == Language.HINDI) "नई कैटेगरी का नाम दर्ज करें" else "Enter New Category Name") },
                            leadingIcon = {
                                Icon(imageVector = Icons.Default.Category, contentDescription = null, tint = BrandGold)
                            },
                            singleLine = true,
                            shape = RoundedCornerShape(10.dp),
                            colors = outlinedFieldColors(),
                            modifier = Modifier.fillMaxWidth()
                        )
                    } else {
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            availableCategories.filter { it != MenuCategory.ALL }.forEach { cat ->
                                val isSelected = selectedCategory == cat
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = if (isSelected) BrandRed else BrandDarkCard,
                                    border = androidx.compose.foundation.BorderStroke(
                                        1.dp,
                                        if (isSelected) BrandGold else BrandDarkBorder
                                    ),
                                    modifier = Modifier.clickable { selectedCategory = cat }
                                ) {
                                    Text(
                                        text = if (language == Language.HINDI) cat.titleHindi else cat.titleEnglish,
                                        color = if (isSelected) Color.White else TextSecondary,
                                        fontSize = 11.sp,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // 3. Diet Type (Veg / Non-Veg / Egg)
                    Text(
                        text = if (language == Language.HINDI) "खान-पान प्रकार (Diet Type)" else "Diet Type",
                        color = BrandGold,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(6.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        DietSelectionChip(
                            label = if (language == Language.HINDI) "वेज (Veg)" else "Veg",
                            isSelected = selectedDiet == DietType.VEG,
                            color = VegColor,
                            onClick = { selectedDiet = DietType.VEG },
                            modifier = Modifier.weight(1f)
                        )

                        DietSelectionChip(
                            label = if (language == Language.HINDI) "नॉन-वेज" else "Non-Veg",
                            isSelected = selectedDiet == DietType.NON_VEG,
                            color = NonVegColor,
                            onClick = { selectedDiet = DietType.NON_VEG },
                            modifier = Modifier.weight(1f)
                        )

                        DietSelectionChip(
                            label = if (language == Language.HINDI) "अण्डा (Egg)" else "Egg",
                            isSelected = selectedDiet == DietType.EGG,
                            color = EggColor,
                            onClick = { selectedDiet = DietType.EGG },
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // 4. Image Photo Selection
                    Text(
                        text = if (language == Language.HINDI) "फोटो / इमेज चुनें (Image)" else "Select Image",
                        color = BrandGold,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(6.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        presetImages.forEachIndexed { index, pair ->
                            val isSelected = selectedImageIndex == index
                            Box(
                                modifier = Modifier
                                    .size(54.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .border(
                                        width = if (isSelected) 2.dp else 1.dp,
                                        color = if (isSelected) BrandGold else BrandDarkBorder,
                                        shape = RoundedCornerShape(10.dp)
                                    )
                                    .clickable { selectedImageIndex = index }
                            ) {
                                Image(
                                    painter = painterResource(id = pair.second),
                                    contentDescription = pair.first,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.matchParentSize()
                                )
                                if (isSelected) {
                                    Box(
                                        modifier = Modifier
                                            .align(Alignment.TopEnd)
                                            .size(16.dp)
                                            .clip(CircleShape)
                                            .background(BrandGold),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Check,
                                            contentDescription = null,
                                            tint = Color.Black,
                                            modifier = Modifier.size(12.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // 5. Pricing & Portions
                    Text(
                        text = if (language == Language.HINDI) "कीमत व पोर्शन (Pricing)" else "Portion & Price (₹)",
                        color = BrandGold,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(6.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = halfPriceText,
                            onValueChange = { halfPriceText = it },
                            label = { Text("हाफ (Half ₹)") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            shape = RoundedCornerShape(10.dp),
                            colors = outlinedFieldColors(),
                            modifier = Modifier.weight(1f)
                        )

                        OutlinedTextField(
                            value = fullPriceText,
                            onValueChange = { fullPriceText = it },
                            label = { Text("फुल (Full ₹)") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            shape = RoundedCornerShape(10.dp),
                            colors = outlinedFieldColors(),
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // 6. Tax Rate (%)
                    Text(
                        text = if (language == Language.HINDI) "टैक्स एवं जीएसटी दर (Tax %)" else "Applicable Tax %",
                        color = BrandGold,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))

                    OutlinedTextField(
                        value = taxRateText,
                        onValueChange = { taxRateText = it },
                        label = { Text(if (language == Language.HINDI) "जीएसटी / टैक्स प्रतिशत (उदा. 5%)" else "GST / Tax Percentage (e.g. 5.0)") },
                        leadingIcon = {
                            Icon(imageVector = Icons.Default.Percent, contentDescription = null, tint = BrandGold)
                        },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        shape = RoundedCornerShape(10.dp),
                        colors = outlinedFieldColors(),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    // 7. Short Description
                    OutlinedTextField(
                        value = descriptionHindi,
                        onValueChange = { descriptionHindi = it },
                        label = { Text(if (language == Language.HINDI) "विवरण (स्वाद व सामग्री)" else "Description") },
                        maxLines = 2,
                        shape = RoundedCornerShape(10.dp),
                        colors = outlinedFieldColors(),
                        modifier = Modifier.fillMaxWidth()
                    )

                    if (errorMessage != null) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = errorMessage ?: "",
                            color = BrandRedLight,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Submit Button
                Button(
                    onClick = {
                        val hName = nameHindi.trim().ifBlank { nameEnglish.trim() }
                        val eName = nameEnglish.trim().ifBlank { nameHindi.trim() }
                        if (hName.isBlank()) {
                            errorMessage = if (language == Language.HINDI) "कृपया आइटम का नाम दर्ज करें" else "Please enter item name"
                            return@Button
                        }

                        val halfP = halfPriceText.toIntOrNull() ?: 30
                        val fullP = fullPriceText.toIntOrNull() ?: (halfP * 2)
                        val tax = taxRateText.toDoubleOrNull() ?: 5.0

                        val finalCategory = if (isNewCategoryMode && customCategoryName.isNotBlank()) {
                            MenuCategory.CUSTOM
                        } else {
                            selectedCategory
                        }

                        val newItem = MenuItem(
                            id = "item_${System.currentTimeMillis()}_${(100..999).random()}",
                            nameHindi = hName,
                            nameEnglish = eName,
                            category = finalCategory,
                            dietType = selectedDiet,
                            prices = listOf(
                                PortionPrice(PortionType.HALF, halfP, "5 Pcs / Half"),
                                PortionPrice(PortionType.FULL, fullP, "10 Pcs / Full")
                            ),
                            descriptionHindi = descriptionHindi.ifBlank { "MOMOS KING स्पेशल स्वादिष्ट व्यंजन" },
                            descriptionEnglish = descriptionEnglish.ifBlank { "MOMOS KING Special dish" },
                            isNew = true,
                            imageRes = presetImages[selectedImageIndex].second,
                            customCategoryName = if (isNewCategoryMode) customCategoryName.trim() else null,
                            taxPercent = tax
                        )

                        onProductAdded(newItem)
                        onDismiss()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = BrandRed),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("submit_add_product_btn")
                ) {
                    Icon(imageVector = Icons.Default.Add, contentDescription = null, tint = Color.White)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (language == Language.HINDI) "मेनू में जोड़ें (Save Item)" else "Add Item to Menu",
                        color = Color.White,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun DietSelectionChip(
    label: String,
    isSelected: Boolean,
    color: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = if (isSelected) color.copy(alpha = 0.25f) else BrandDarkCard,
        border = androidx.compose.foundation.BorderStroke(
            width = if (isSelected) 1.5.dp else 1.dp,
            color = if (isSelected) color else BrandDarkBorder
        ),
        modifier = modifier.clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.padding(vertical = 8.dp, horizontal = 6.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(color)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = label,
                color = if (isSelected) color else TextSecondary,
                fontSize = 12.sp,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
            )
        }
    }
}

@Composable
private fun outlinedFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedContainerColor = BrandDarkCard,
    unfocusedContainerColor = BrandDarkCard,
    focusedBorderColor = BrandGold,
    unfocusedBorderColor = BrandDarkBorder,
    focusedTextColor = TextPrimary,
    unfocusedTextColor = TextPrimary,
    focusedLabelColor = BrandGold,
    unfocusedLabelColor = TextSecondary
)
