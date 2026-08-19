package com.example.data.model

enum class DietType {
    VEG,
    NON_VEG,
    EGG
}

enum class PortionType(val labelHindi: String, val labelEnglish: String) {
    HALF("हाफ", "Half"),
    FULL("फुल", "Full"),
    FULL_FRY("फुल (फ्राई)", "Full (Fry)"),
    STANDARD("सिंगल", "Standard")
}

data class PortionPrice(
    val portion: PortionType,
    val price: Int,
    val pieceCount: String? = null // e.g., "5 Pcs", "10 Pcs", "2 Pcs", "4 Pcs"
)

enum class MenuCategory(
    val titleHindi: String,
    val titleEnglish: String,
    val iconName: String
) {
    ALL("सभी", "All Items", "restaurant"),
    MOMOS("मॉमोज", "Momos", "rice_bowl"),
    ROLLS("रोल", "Rolls", "lunch_dining"),
    CHOWMEIN("चाऊमीन", "Chowmein & Noodles", "ramen_dining"),
    BURGER("बर्गर", "Burgers", "lunch_dining"),
    EGG("अण्डा", "Egg Specials", "egg"),
    MAGGI("मैगी", "Maggi", "soup_kitchen"),
    SANDWICH("सैंडविच", "Sandwiches", "breakfast_dining"),
    PASTA("पास्ता", "Pasta", "dinner_dining"),
    RICE("राइस", "Fried Rice", "rice_bowl"),
    SOUTH_INDIAN("साउथ इंडियन", "South Indian", "bakery_dining"),
    POPCORN("पॉपकॉर्न", "Popcorn", "popcorn"),
    SPECIAL_PARTY("विशेष ऑर्डर", "Special Party Order (₹120/Kg)", "celebration"),
    CUSTOM("अन्य / नया", "Custom / New", "category")
}

data class MenuItem(
    val id: String,
    val nameHindi: String,
    val nameEnglish: String,
    val category: MenuCategory,
    val dietType: DietType,
    val prices: List<PortionPrice>,
    val descriptionHindi: String,
    val descriptionEnglish: String,
    val isBestseller: Boolean = false,
    val isNew: Boolean = false,
    val imageRes: Int? = null,
    val customCategoryName: String? = null,
    val taxPercent: Double = 5.0
)
