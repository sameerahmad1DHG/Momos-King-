package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.BreakfastDining
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Fastfood
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.LocalDining
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.LunchDining
import androidx.compose.material.icons.filled.RamenDining
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.RiceBowl
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.local.CartItemEntity
import com.example.data.model.DietType
import com.example.data.model.MenuCategory
import com.example.data.model.MenuItem
import com.example.data.model.PortionPrice
import com.example.data.model.ShoppingCart
import com.example.ui.components.AddProductDialog
import com.example.ui.components.CartBottomSheet
import com.example.ui.components.DietaryIndicator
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
import com.example.ui.viewmodel.FilterState
import com.example.ui.viewmodel.Language

@OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
fun MenuScreen(
    filteredItems: List<MenuItem>,
    filterState: FilterState,
    shoppingCart: ShoppingCart,
    language: Language,
    onSearchChange: (String) -> Unit,
    onCategorySelect: (MenuCategory) -> Unit,
    onDietFilterSelect: (DietType?) -> Unit,
    onItemClick: (MenuItem) -> Unit,
    onQuickAdd: (MenuItem, PortionPrice) -> Unit,
    onQuantityChange: (CartItemEntity, Int) -> Unit,
    onRemoveCartItem: (CartItemEntity) -> Unit,
    onCheckout: () -> Unit,
    onAddNewProduct: (MenuItem) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showCartSheet by remember { mutableStateOf(false) }
    var showAddProductDialog by remember { mutableStateOf(false) }

    val categoriesList = listOf(
        MenuCategory.ALL,
        MenuCategory.MOMOS,
        MenuCategory.ROLLS,
        MenuCategory.BURGER,
        MenuCategory.CHOWMEIN,
        MenuCategory.SANDWICH,
        MenuCategory.EGG,
        MenuCategory.MAGGI,
        MenuCategory.PASTA,
        MenuCategory.RICE,
        MenuCategory.SOUTH_INDIAN,
        MenuCategory.POPCORN,
        MenuCategory.CUSTOM
    )

    Box(modifier = modifier.fillMaxSize().background(BrandBlack)) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .testTag("menu_screen_root")
        ) {
            // 1. Menu Header with Official Brand Identity & Add Item button
            item {
                MenuHeaderBanner(
                    language = language,
                    onBack = onBack,
                    onAddNewProductClick = { showAddProductDialog = true }
                )
            }

            // 2. Prominent Search Bar (Top of Menu Screen)
            item {
                TopSearchBarSection(
                    searchQuery = filterState.searchQuery,
                    language = language,
                    onSearchChange = onSearchChange,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
                )
            }

            // 3. Category Filter Chips Carousel (Momos, Rolls, Burgers, etc.)
            item {
                TopCategoryFilterCarousel(
                    categories = categoriesList,
                    selectedCategory = filterState.selectedCategory,
                    language = language,
                    onCategorySelect = onCategorySelect,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }

            // 4. Dietary Quick-Filters (All, Veg, Non-Veg, Egg)
            item {
                DietaryFilterBar(
                    selectedDiet = filterState.selectedDiet,
                    language = language,
                    onDietFilterSelect = onDietFilterSelect,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                )
            }

            // 5. Featured Quick-Pick Spotlight (when on All and not searching)
            if (filterState.selectedCategory == MenuCategory.ALL && filterState.searchQuery.isBlank()) {
                item {
                    FeaturedCategoryHighlights(
                        language = language,
                        onSelectCategory = onCategorySelect,
                        modifier = Modifier.padding(top = 10.dp, bottom = 6.dp)
                    )
                }
            }

            // 6. Section Header & Results Count
            item {
                val currentCatTitle = if (language == Language.HINDI)
                    filterState.selectedCategory.titleHindi
                else
                    filterState.selectedCategory.titleEnglish

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .clip(CircleShape)
                                .background(BrandRed)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (filterState.searchQuery.isNotBlank())
                                (if (language == Language.HINDI) "सर्च परिणाम (${filteredItems.size})" else "Search Results (${filteredItems.size})")
                            else
                                "$currentCatTitle (${filteredItems.size})",
                            color = BrandGoldLight,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    if (filterState.searchQuery.isNotBlank()) {
                        Text(
                            text = "\"${filterState.searchQuery}\"",
                            color = TextSecondary,
                            fontSize = 12.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            // 7. Food Items List
            if (filteredItems.isEmpty()) {
                item {
                    EmptySearchResults(
                        searchQuery = filterState.searchQuery,
                        language = language,
                        onClear = {
                            onSearchChange("")
                            onCategorySelect(MenuCategory.ALL)
                            onDietFilterSelect(null)
                        }
                    )
                }
            } else {
                items(filteredItems, key = { it.id }) { item ->
                    EnhancedFoodItemCard(
                        item = item,
                        language = language,
                        onItemClick = onItemClick,
                        onQuickAdd = onQuickAdd,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                    )
                }
            }

            // Spacer for bottom cart FAB
            item {
                Spacer(modifier = Modifier.height(110.dp))
            }
        }

        // Floating Action Buttons (Cart FAB & Add Product FAB)
        Column(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .navigationBarsPadding()
                .padding(16.dp),
            horizontalAlignment = Alignment.End,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Add Product Button
            FloatingActionButton(
                onClick = { showAddProductDialog = true },
                containerColor = BrandDarkCard,
                contentColor = BrandGold,
                shape = CircleShape,
                elevation = FloatingActionButtonDefaults.elevation(defaultElevation = 4.dp),
                modifier = Modifier
                    .size(48.dp)
                    .border(1.dp, BrandGoldDark, CircleShape)
                    .testTag("menu_add_product_fab")
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add Product",
                    modifier = Modifier.size(24.dp)
                )
            }

            // Cart FAB with Badge and Grand Total
            ExtendedFloatingActionButton(
                onClick = { showCartSheet = true },
                containerColor = BrandRed,
                contentColor = Color.White,
                shape = RoundedCornerShape(24.dp),
                elevation = FloatingActionButtonDefaults.elevation(defaultElevation = 8.dp),
                modifier = Modifier
                    .border(1.5.dp, BrandGold, RoundedCornerShape(24.dp))
                    .testTag("menu_cart_fab")
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    BadgedBox(
                        badge = {
                            if (shoppingCart.totalItemCount > 0) {
                                Badge(
                                    containerColor = BrandGold,
                                    contentColor = Color.Black
                                ) {
                                    Text(
                                        text = "${shoppingCart.totalItemCount}",
                                        fontWeight = FontWeight.Black,
                                        fontSize = 11.sp
                                    )
                                }
                            }
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.ShoppingBag,
                            contentDescription = "Cart",
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Text(
                        text = if (shoppingCart.totalItemCount > 0) {
                            "₹${shoppingCart.grandTotal} • ${if (language == Language.HINDI) "कार्ट देखें" else "View Cart"}"
                        } else {
                            if (language == Language.HINDI) "कार्ट (खाली)" else "View Cart"
                        },
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        }

        // Cart Modal Bottom Sheet
        if (showCartSheet) {
            CartBottomSheet(
                shoppingCart = shoppingCart,
                language = language,
                onDismiss = { showCartSheet = false },
                onQuantityChange = onQuantityChange,
                onRemoveItem = onRemoveCartItem,
                onCheckout = {
                    showCartSheet = false
                    onCheckout()
                }
            )
        }

        // Add Product Dialog
        if (showAddProductDialog) {
            AddProductDialog(
                availableCategories = categoriesList,
                language = language,
                onDismiss = { showAddProductDialog = false },
                onProductAdded = onAddNewProduct
            )
        }
    }
}

@Composable
private fun MenuHeaderBanner(
    language: Language,
    onBack: () -> Unit,
    onAddNewProductClick: () -> Unit = {}
) {
    Surface(
        color = BrandDarkSurface,
        modifier = Modifier
            .fillMaxWidth()
            .border(
                1.dp,
                Brush.verticalGradient(listOf(BrandGoldDark, BrandDarkBorder)),
                RoundedCornerShape(bottomStart = 20.dp, bottomEnd = 20.dp)
            )
            .clip(RoundedCornerShape(bottomStart = 20.dp, bottomEnd = 20.dp))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF33140E),
                            BrandDarkSurface,
                            BrandBlack
                        )
                    )
                )
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(BrandDarkCard)
                            .testTag("menu_header_back_btn")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = BrandGoldLight,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    // Official MOMOS KING Logo
                    Image(
                        painter = painterResource(id = R.drawable.momos_king_logo),
                        contentDescription = "MOMOS KING Logo",
                        modifier = Modifier
                            .size(42.dp)
                            .clip(CircleShape)
                            .border(1.5.dp, BrandGold, CircleShape),
                        contentScale = ContentScale.Fit
                    )

                    Spacer(modifier = Modifier.width(10.dp))

                    Column {
                        Text(
                            text = "MOMOS KING",
                            color = BrandGold,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Black,
                            letterSpacing = 0.5.sp
                        )
                        Text(
                            text = if (language == Language.HINDI) "स्वादिष्ट मोमोज, रोल व बर्गर" else "Momos, Rolls, Burgers & Noodles",
                            color = TextSecondary,
                            fontSize = 11.sp,
                            maxLines = 1
                        )
                    }
                }

                // Add Product Button
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = BrandDarkCard,
                    border = androidx.compose.foundation.BorderStroke(1.dp, BrandGold),
                    modifier = Modifier
                        .clickable { onAddNewProductClick() }
                        .testTag("menu_header_add_product_btn")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Add Item",
                            tint = BrandGold,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = if (language == Language.HINDI) "+ आइटम" else "+ Item",
                            color = BrandGoldLight,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TopSearchBarSection(
    searchQuery: String,
    language: Language,
    onSearchChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = searchQuery,
        onValueChange = onSearchChange,
        placeholder = {
            Text(
                text = if (language == Language.HINDI)
                    "मोमोज, रोल, बर्गर या चाऊमीन खोजें..."
                else
                    "Search momos, rolls, burgers, chowmein...",
                color = TextMuted,
                fontSize = 13.sp
            )
        },
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Search",
                tint = BrandGold,
                modifier = Modifier.size(22.dp)
            )
        },
        trailingIcon = {
            if (searchQuery.isNotEmpty()) {
                IconButton(onClick = { onSearchChange("") }) {
                    Icon(
                        imageVector = Icons.Default.Clear,
                        contentDescription = "Clear search",
                        tint = BrandGoldLight
                    )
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
            unfocusedTextColor = TextPrimary,
            cursorColor = BrandGold
        ),
        modifier = modifier
            .fillMaxWidth()
            .testTag("menu_top_search_bar")
    )
}

@Composable
private fun TopCategoryFilterCarousel(
    categories: List<MenuCategory>,
    selectedCategory: MenuCategory,
    language: Language,
    onCategorySelect: (MenuCategory) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyRow(
        modifier = modifier
            .fillMaxWidth()
            .testTag("top_category_filter_carousel"),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 16.dp)
    ) {
        items(categories) { category ->
            val isSelected = selectedCategory == category
            val title = if (language == Language.HINDI) category.titleHindi else category.titleEnglish
            val icon = getCategoryIcon(category)

            val animatedBg by animateColorAsState(
                targetValue = if (isSelected) BrandRed else BrandDarkCard,
                label = "cat_chip_bg"
            )
            val animatedBorder by animateColorAsState(
                targetValue = if (isSelected) BrandGold else BrandDarkBorder,
                label = "cat_chip_border"
            )

            Surface(
                shape = RoundedCornerShape(20.dp),
                color = animatedBg,
                border = androidx.compose.foundation.BorderStroke(1.dp, animatedBorder),
                modifier = Modifier
                    .clickable { onCategorySelect(category) }
                    .testTag("category_filter_chip_${category.name}")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = if (isSelected) BrandGoldLight else BrandGold,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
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

private fun getCategoryIcon(category: MenuCategory): ImageVector {
    return when (category) {
        MenuCategory.ALL -> Icons.Default.Restaurant
        MenuCategory.MOMOS -> Icons.Default.RiceBowl
        MenuCategory.ROLLS -> Icons.Default.LunchDining
        MenuCategory.BURGER -> Icons.Default.Fastfood
        MenuCategory.CHOWMEIN -> Icons.Default.RamenDining
        MenuCategory.SANDWICH -> Icons.Default.BreakfastDining
        MenuCategory.EGG -> Icons.Default.LocalDining
        else -> Icons.Default.LocalDining
    }
}

@Composable
private fun DietaryFilterBar(
    selectedDiet: DietType?,
    language: Language,
    onDietFilterSelect: (DietType?) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        DietFilterPill(
            label = if (language == Language.HINDI) "सभी (All)" else "All",
            isSelected = selectedDiet == null,
            activeColor = BrandGold,
            onClick = { onDietFilterSelect(null) },
            modifier = Modifier.weight(1f)
        )

        DietFilterPill(
            label = if (language == Language.HINDI) "वेज" else "Veg",
            isSelected = selectedDiet == DietType.VEG,
            activeColor = VegColor,
            onClick = { onDietFilterSelect(DietType.VEG) },
            modifier = Modifier.weight(1f),
            indicator = { DietaryIndicator(dietType = DietType.VEG) }
        )

        DietFilterPill(
            label = if (language == Language.HINDI) "नॉन-वेज" else "Non-Veg",
            isSelected = selectedDiet == DietType.NON_VEG,
            activeColor = NonVegColor,
            onClick = { onDietFilterSelect(DietType.NON_VEG) },
            modifier = Modifier.weight(1f),
            indicator = { DietaryIndicator(dietType = DietType.NON_VEG) }
        )

        DietFilterPill(
            label = if (language == Language.HINDI) "अण्डा" else "Egg",
            isSelected = selectedDiet == DietType.EGG,
            activeColor = EggColor,
            onClick = { onDietFilterSelect(DietType.EGG) },
            modifier = Modifier.weight(1f),
            indicator = { DietaryIndicator(dietType = DietType.EGG) }
        )
    }
}

@Composable
private fun DietFilterPill(
    label: String,
    isSelected: Boolean,
    activeColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    indicator: (@Composable () -> Unit)? = null
) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = if (isSelected) activeColor.copy(alpha = 0.22f) else BrandDarkCard,
        border = androidx.compose.foundation.BorderStroke(
            width = if (isSelected) 1.5.dp else 1.dp,
            color = if (isSelected) activeColor else BrandDarkBorder
        ),
        modifier = modifier.clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.padding(vertical = 7.dp, horizontal = 4.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (indicator != null) {
                indicator()
                Spacer(modifier = Modifier.width(4.dp))
            }
            Text(
                text = label,
                color = if (isSelected) activeColor else TextSecondary,
                fontSize = 12.sp,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
            )
        }
    }
}

@Composable
private fun FeaturedCategoryHighlights(
    language: Language,
    onSelectCategory: (MenuCategory) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.LocalFireDepartment,
                contentDescription = null,
                tint = BrandRedLight,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = if (language == Language.HINDI) "लोकप्रिय श्रेणियां (Popular Specials)" else "Popular Specials",
                color = BrandGoldLight,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 16.dp)
        ) {
            // Momos Card
            item {
                SpotlightCategoryCard(
                    title = if (language == Language.HINDI) "मोमोज (Momos)" else "Momos Special",
                    subtitle = if (language == Language.HINDI) "स्टीम • फ्राइड • ग्रेवी" else "Steam • Fried • Gravy",
                    priceTag = "Starting ₹25",
                    imageRes = R.drawable.category_momos,
                    gradientColors = listOf(BrandRedDark, Color(0xFF6B1115)),
                    onClick = { onSelectCategory(MenuCategory.MOMOS) }
                )
            }

            // Rolls Card
            item {
                SpotlightCategoryCard(
                    title = if (language == Language.HINDI) "काठी रोल (Rolls)" else "Kathi Rolls",
                    subtitle = if (language == Language.HINDI) "वेज • पनीर • चिकन रोल" else "Veg • Paneer • Chicken",
                    priceTag = "Starting ₹40",
                    imageRes = R.drawable.category_rolls,
                    gradientColors = listOf(Color(0xFF6E430B), Color(0xFF382103)),
                    onClick = { onSelectCategory(MenuCategory.ROLLS) }
                )
            }

            // Burger Card
            item {
                SpotlightCategoryCard(
                    title = if (language == Language.HINDI) "बर्गर (Burgers)" else "Crispy Burgers",
                    subtitle = if (language == Language.HINDI) "चीज • पनीर • चिकन" else "Cheese • Paneer • Patty",
                    priceTag = "Starting ₹35",
                    imageRes = R.drawable.category_burger,
                    gradientColors = listOf(Color(0xFF5E1B0E), Color(0xFF2E0C06)),
                    onClick = { onSelectCategory(MenuCategory.BURGER) }
                )
            }

            // Chowmein Card
            item {
                SpotlightCategoryCard(
                    title = if (language == Language.HINDI) "चाऊमीन (Noodles)" else "Chowmein & Noodles",
                    subtitle = if (language == Language.HINDI) "हक्का • सिंगापुर • चिकन" else "Hakka • Singapore • Egg",
                    priceTag = "Starting ₹35",
                    imageRes = R.drawable.category_noodles,
                    gradientColors = listOf(Color(0xFF5C2B10), Color(0xFF2E1305)),
                    onClick = { onSelectCategory(MenuCategory.CHOWMEIN) }
                )
            }
        }
    }
}

@Composable
private fun SpotlightCategoryCard(
    title: String,
    subtitle: String,
    priceTag: String,
    imageRes: Int,
    gradientColors: List<Color>,
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = BrandDarkCard),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = Modifier
            .width(180.dp)
            .border(1.dp, BrandGoldDark.copy(alpha = 0.5f), RoundedCornerShape(16.dp))
            .clickable { onClick() }
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.verticalGradient(gradientColors))
        ) {
            Column(modifier = Modifier.padding(10.dp)) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(90.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(BrandDarkSurface)
                ) {
                    Image(
                        painter = painterResource(id = imageRes),
                        contentDescription = title,
                        modifier = Modifier.matchParentSize(),
                        contentScale = ContentScale.Crop
                    )

                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(6.dp)
                            .clip(RoundedCornerShape(6.dp))
                            .background(BrandGold)
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = priceTag,
                            color = BrandBlack,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Black
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = title,
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1
                )

                Text(
                    text = subtitle,
                    color = BrandGoldLight,
                    fontSize = 11.sp,
                    maxLines = 1
                )
            }
        }
    }
}

@Composable
private fun EmptySearchResults(
    searchQuery: String,
    language: Language,
    onClear: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(40.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                imageVector = Icons.Default.Fastfood,
                contentDescription = null,
                tint = TextMuted,
                modifier = Modifier.size(52.dp)
            )
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = if (language == Language.HINDI)
                    "'$searchQuery' के लिए कोई व्यंजन नहीं मिला!"
                else
                    "No items found for '$searchQuery'!",
                color = TextPrimary,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = if (language == Language.HINDI)
                    "कृपया मोमोज, रोल, चाऊमीन या बर्गर जैसे अन्य शब्द सर्च करें."
                else
                    "Try searching for Momos, Rolls, Burgers or Chowmein.",
                color = TextSecondary,
                fontSize = 12.sp,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = onClear,
                colors = ButtonDefaults.buttonColors(containerColor = BrandRed),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text(
                    text = if (language == Language.HINDI) "सर्च रीसेट करें (Show All)" else "Clear Filters",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun EnhancedFoodItemCard(
    item: MenuItem,
    language: Language,
    onItemClick: (MenuItem) -> Unit,
    onQuickAdd: (MenuItem, PortionPrice) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = BrandDarkCard),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, BrandDarkBorder, RoundedCornerShape(16.dp))
            .clickable { onItemClick(item) }
            .testTag("menu_food_item_${item.id}")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        DietaryIndicator(dietType = item.dietType)

                        Spacer(modifier = Modifier.width(8.dp))

                        if (item.isBestseller) {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(BrandGold)
                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Star,
                                        contentDescription = null,
                                        tint = Color.Black,
                                        modifier = Modifier.size(10.dp)
                                    )
                                    Spacer(modifier = Modifier.width(2.dp))
                                    Text(
                                        text = if (language == Language.HINDI) "बेस्टसेलर" else "BESTSELLER",
                                        color = Color.Black,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(6.dp))
                        }

                        if (item.isNew) {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(BrandRed)
                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = if (language == Language.HINDI) "नया" else "NEW",
                                    color = Color.White,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = if (language == Language.HINDI) item.nameHindi else item.nameEnglish,
                        color = TextPrimary,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )

                    if (language == Language.HINDI && item.nameEnglish.isNotBlank()) {
                        Text(
                            text = item.nameEnglish,
                            color = TextMuted,
                            fontSize = 12.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = if (language == Language.HINDI) item.descriptionHindi else item.descriptionEnglish,
                        color = TextSecondary,
                        fontSize = 12.sp,
                        lineHeight = 16.sp,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                val imgRes = item.imageRes ?: R.drawable.momos_king_logo
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(BrandDarkSurface)
                        .border(1.dp, BrandDarkBorder, RoundedCornerShape(12.dp))
                ) {
                    Image(
                        painter = painterResource(id = imgRes),
                        contentDescription = item.nameEnglish,
                        contentScale = if (item.imageRes != null) ContentScale.Crop else ContentScale.Fit,
                        modifier = Modifier.matchParentSize()
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                item.prices.forEach { portionPrice ->
                    val portionLabel = if (language == Language.HINDI)
                        portionPrice.portion.labelHindi
                    else
                        portionPrice.portion.labelEnglish
                    val pieceText = portionPrice.pieceCount?.let { " ($it)" } ?: ""

                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = BrandDarkSurface,
                        border = androidx.compose.foundation.BorderStroke(1.dp, BrandGold.copy(alpha = 0.4f)),
                        modifier = Modifier.clickable { onQuickAdd(item, portionPrice) }
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            Column {
                                Text(
                                    text = "$portionLabel$pieceText",
                                    color = TextSecondary,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Medium
                                )
                                Text(
                                    text = "₹${portionPrice.price}",
                                    color = BrandGoldLight,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Box(
                                modifier = Modifier
                                    .size(22.dp)
                                    .clip(CircleShape)
                                    .background(BrandRed),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Add,
                                    contentDescription = "Add",
                                    tint = Color.White,
                                    modifier = Modifier.size(14.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
