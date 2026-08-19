package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Fastfood
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.DietType
import com.example.data.model.MenuCategory
import com.example.data.model.MenuItem
import com.example.data.model.PortionPrice
import com.example.ui.components.DietaryIndicator
import com.example.ui.components.MenuItemCard
import com.example.ui.components.TimingsCard
import com.example.ui.theme.BrandBlack
import com.example.ui.theme.BrandDarkBorder
import com.example.ui.theme.BrandDarkCard
import com.example.ui.theme.BrandDarkSurface
import com.example.ui.theme.BrandGold
import com.example.ui.theme.BrandGoldDark
import com.example.ui.theme.BrandGoldLight
import com.example.ui.theme.BrandRed
import com.example.ui.theme.BrandRedDark
import com.example.ui.theme.EggColor
import com.example.ui.theme.NonVegColor
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.VegColor
import com.example.ui.viewmodel.FilterState
import com.example.ui.viewmodel.Language

@Composable
fun HomeScreen(
    filteredItems: List<MenuItem>,
    filterState: FilterState,
    language: Language,
    onSearchChange: (String) -> Unit,
    onCategorySelect: (MenuCategory) -> Unit,
    onDietFilterSelect: (DietType?) -> Unit,
    onItemClick: (MenuItem) -> Unit,
    onQuickAdd: (MenuItem, PortionPrice) -> Unit,
    onSpecialPartyClick: () -> Unit,
    onBrowseMenuClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(BrandBlack)
            .testTag("home_screen_list")
    ) {
        // 1. Hero Brand Section with Official MOMOS KING Logo
        item {
            HeroBrandSection(
                language = language,
                onOrderNow = { onCategorySelect(MenuCategory.MOMOS) },
                onBrowseMenu = onBrowseMenuClick,
                onSpecialPartyClick = onSpecialPartyClick
            )
        }

        // 2. Schedule Timings & Service Points Card
        item {
            TimingsCard(
                language = language,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )
        }

        // 3. Special Party Order Banner (₹120/Kg)
        item {
            SpecialPartyPromoCard(
                language = language,
                onClick = onSpecialPartyClick,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
            )
        }

        // 4. Search Bar & Diet Filters
        item {
            SearchAndFilterSection(
                searchQuery = filterState.searchQuery,
                selectedDiet = filterState.selectedDiet,
                language = language,
                onSearchChange = onSearchChange,
                onDietFilterSelect = onDietFilterSelect,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )
        }

        // 5. Category Chips Carousel
        item {
            CategoryChipsRow(
                selectedCategory = filterState.selectedCategory,
                language = language,
                onCategorySelect = onCategorySelect,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }

        // 6. Menu Section Header
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                val categoryTitle = if (language == Language.HINDI)
                    filterState.selectedCategory.titleHindi
                else
                    filterState.selectedCategory.titleEnglish

                Text(
                    text = if (filterState.selectedCategory == MenuCategory.ALL)
                        (if (language == Language.HINDI) "हमारा पूरा मेनू (${filteredItems.size})" else "Full Menu (${filteredItems.size})")
                    else
                        "$categoryTitle (${filteredItems.size})",
                    color = BrandGoldLight,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold
                )

                if (filterState.selectedDiet != null) {
                    Text(
                        text = "Filtered",
                        color = BrandGold,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }

        // 7. Menu Items List
        if (filteredItems.isEmpty()) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (language == Language.HINDI) "कोई आइटम नहीं मिला! सर्च बदलकर देखें." else "No items found matching your search.",
                        color = TextSecondary,
                        fontSize = 14.sp,
                        textAlign = TextAlign.Center
                    )
                }
            }
        } else {
            items(filteredItems, key = { it.id }) { item ->
                MenuItemCard(
                    item = item,
                    language = language,
                    onItemClick = onItemClick,
                    onQuickAdd = onQuickAdd,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                )
            }
        }

        // Bottom space for floating cart bar
        item {
            Spacer(modifier = Modifier.height(90.dp))
        }
    }
}

@Composable
private fun HeroBrandSection(
    language: Language,
    onOrderNow: () -> Unit,
    onBrowseMenu: () -> Unit,
    onSpecialPartyClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp),
        colors = CardDefaults.cardColors(containerColor = BrandDarkSurface),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        modifier = modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                brush = Brush.verticalGradient(listOf(BrandGoldDark, BrandDarkBorder)),
                shape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)
            )
            .testTag("home_hero_section")
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF2C130D),
                            BrandDarkSurface,
                            BrandBlack
                        )
                    )
                )
                .padding(horizontal = 16.dp, vertical = 18.dp)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                // Official MOMOS KING Logo
                Box(
                    modifier = Modifier
                        .size(130.dp)
                        .clip(CircleShape)
                        .border(2.dp, BrandGold, CircleShape)
                        .background(Color.Black),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.momos_king_logo),
                        contentDescription = "MOMOS KING Logo",
                        modifier = Modifier
                            .size(126.dp)
                            .clip(CircleShape)
                            .testTag("hero_brand_logo"),
                        contentScale = ContentScale.Fit
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Location badge
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(BrandRed)
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "📍 गोला बाजार (Gola Bazar)",
                        color = Color.White,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Main Tagline
                Text(
                    text = "“स्वाद वही, भरोसा नया!”",
                    color = BrandGoldLight,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Black,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(4.dp))

                // Subtitle
                Text(
                    text = if (language == Language.HINDI)
                        "गरमा-गरम Momos और Fast Food अब आसानी से Order करें."
                    else
                        "Order sizzling hot Momos & Fast Food conveniently online.",
                    color = TextSecondary,
                    fontSize = 13.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Buttons: Order Now & Browse Menu
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = onOrderNow,
                        colors = ButtonDefaults.buttonColors(containerColor = BrandRed),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(44.dp)
                            .testTag("hero_order_now_btn")
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Fastfood,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (language == Language.HINDI) "Order Now" else "Order Now",
                                color = Color.White,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    OutlinedButton(
                        onClick = onBrowseMenu,
                        shape = RoundedCornerShape(12.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, BrandGold),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = BrandGold),
                        modifier = Modifier
                            .weight(1f)
                            .height(44.dp)
                            .testTag("hero_browse_menu_btn")
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.RestaurantMenu,
                                contentDescription = null,
                                tint = BrandGold,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (language == Language.HINDI) "Browse Menu" else "Browse Menu",
                                color = BrandGold,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SpecialPartyPromoCard(
    language: Language,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF24150D)),
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, BrandGoldDark, RoundedCornerShape(14.dp))
            .clickable { onClick() }
            .testTag("party_order_promo_card")
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(BrandGold),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Celebration,
                    contentDescription = null,
                    tint = BrandBlack,
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = if (language == Language.HINDI) "विशेष पार्टी ऑर्डर" else "Special Custom Party Order",
                        color = BrandGoldLight,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(4.dp))
                            .background(BrandRed)
                            .padding(horizontal = 4.dp, vertical = 2.dp)
                    ) {
                        Text(text = "₹120/Kg", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Black)
                    }
                }
                Text(
                    text = if (language == Language.HINDI)
                        "बिरयानी, चिल्ली कबाब, चिकन पकोड़ा, हांडी मटन, मटर पनीर..."
                    else
                        "Biryani, Handi Mutton, Chilli Kebab & special catering dishes",
                    color = TextSecondary,
                    fontSize = 11.sp,
                    maxLines = 1
                )
            }
        }
    }
}

@Composable
private fun SearchAndFilterSection(
    searchQuery: String,
    selectedDiet: DietType?,
    language: Language,
    onSearchChange: (String) -> Unit,
    onDietFilterSelect: (DietType?) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        // Search text field
        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchChange,
            placeholder = {
                Text(
                    text = if (language == Language.HINDI) "मोमोज, रोल, चाऊमीन, बर्गर सर्च करें..." else "Search momos, rolls, noodles...",
                    color = TextMuted,
                    fontSize = 13.sp
                )
            },
            leadingIcon = {
                Icon(imageVector = Icons.Default.Search, contentDescription = "Search", tint = BrandGold)
            },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { onSearchChange("") }) {
                        Icon(imageVector = Icons.Default.Clear, contentDescription = "Clear", tint = TextSecondary)
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = BrandDarkCard,
                unfocusedContainerColor = BrandDarkCard,
                focusedBorderColor = BrandGold,
                unfocusedBorderColor = BrandDarkBorder,
                focusedTextColor = TextPrimary,
                unfocusedTextColor = TextPrimary
            ),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("menu_search_input")
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Dietary Filter Chips
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            DietFilterChip(
                label = if (language == Language.HINDI) "सभी (All)" else "All",
                isSelected = selectedDiet == null,
                onClick = { onDietFilterSelect(null) },
                activeColor = BrandGold,
                modifier = Modifier.weight(1f)
            )

            DietFilterChip(
                label = if (language == Language.HINDI) "वेज" else "Veg",
                isSelected = selectedDiet == DietType.VEG,
                onClick = { onDietFilterSelect(DietType.VEG) },
                activeColor = VegColor,
                indicator = { DietaryIndicator(dietType = DietType.VEG) },
                modifier = Modifier.weight(1f)
            )

            DietFilterChip(
                label = if (language == Language.HINDI) "नॉन-वेज" else "Non-Veg",
                isSelected = selectedDiet == DietType.NON_VEG,
                onClick = { onDietFilterSelect(DietType.NON_VEG) },
                activeColor = NonVegColor,
                indicator = { DietaryIndicator(dietType = DietType.NON_VEG) },
                modifier = Modifier.weight(1f)
            )

            DietFilterChip(
                label = if (language == Language.HINDI) "अण्डा" else "Egg",
                isSelected = selectedDiet == DietType.EGG,
                onClick = { onDietFilterSelect(DietType.EGG) },
                activeColor = EggColor,
                indicator = { DietaryIndicator(dietType = DietType.EGG) },
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun DietFilterChip(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    activeColor: Color,
    modifier: Modifier = Modifier,
    indicator: (@Composable () -> Unit)? = null
) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = if (isSelected) activeColor.copy(alpha = 0.2f) else BrandDarkCard,
        border = androidx.compose.foundation.BorderStroke(
            width = if (isSelected) 1.5.dp else 1.dp,
            color = if (isSelected) activeColor else BrandDarkBorder
        ),
        modifier = modifier.clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            if (indicator != null) {
                indicator()
                Spacer(modifier = Modifier.width(4.dp))
            }
            Text(
                text = label,
                color = if (isSelected) activeColor else TextSecondary,
                fontSize = 12.sp,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
            )
        }
    }
}

@Composable
private fun CategoryChipsRow(
    selectedCategory: MenuCategory,
    language: Language,
    onCategorySelect: (MenuCategory) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyRow(
        modifier = modifier
            .fillMaxWidth()
            .testTag("category_chips_row"),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 16.dp)
    ) {
        items(MenuCategory.values()) { category ->
            val isSelected = selectedCategory == category
            val title = if (language == Language.HINDI) category.titleHindi else category.titleEnglish

            Surface(
                shape = RoundedCornerShape(20.dp),
                color = if (isSelected) BrandRed else BrandDarkCard,
                border = androidx.compose.foundation.BorderStroke(
                    width = 1.dp,
                    color = if (isSelected) BrandGold else BrandDarkBorder
                ),
                modifier = Modifier
                    .clickable { onCategorySelect(category) }
                    .testTag("category_chip_${category.name}")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = title,
                        color = if (isSelected) Color.White else TextSecondary,
                        fontSize = 13.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                    )
                }
            }
        }
    }
}
