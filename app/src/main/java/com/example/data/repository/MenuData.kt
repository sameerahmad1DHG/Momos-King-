package com.example.data.repository

import com.example.R
import com.example.data.model.DietType
import com.example.data.model.MenuCategory
import com.example.data.model.MenuItem
import com.example.data.model.PortionPrice
import com.example.data.model.PortionType

object MenuData {
    val items: List<MenuItem> = listOf(
        // MOMOS
        MenuItem(
            id = "momo_veg",
            nameHindi = "वेज मोमोज",
            nameEnglish = "Veg Momos",
            category = MenuCategory.MOMOS,
            dietType = DietType.VEG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 25, "5 Pcs"),
                PortionPrice(PortionType.FULL, 50, "10 Pcs"),
                PortionPrice(PortionType.FULL_FRY, 60, "10 Pcs Fry")
            ),
            descriptionHindi = "ताजी सब्जियों से भरे स्टीम या फ्राई मोमोज, तीखी लाल चटनी व मायोनीज के साथ",
            descriptionEnglish = "Fresh garden vegetables filled steamed or crispy fried momos served with fiery red chutney & mayo",
            isBestseller = true,
            imageRes = R.drawable.category_momos
        ),
        MenuItem(
            id = "momo_paneer",
            nameHindi = "पनीर मोमोज",
            nameEnglish = "Paneer Momos",
            category = MenuCategory.MOMOS,
            dietType = DietType.VEG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 40, "5 Pcs"),
                PortionPrice(PortionType.FULL, 80, "10 Pcs"),
                PortionPrice(PortionType.FULL_FRY, 90, "10 Pcs Fry")
            ),
            descriptionHindi = "मुलायम फ्रेश पनीर और मसालों से भरे लजीज मोमोज",
            descriptionEnglish = "Rich cottage cheese stuffed momos spiced to perfection",
            isBestseller = true,
            imageRes = R.drawable.category_momos
        ),
        MenuItem(
            id = "momo_chilli",
            nameHindi = "चिल्ली मोमोज",
            nameEnglish = "Chilli Momos",
            category = MenuCategory.MOMOS,
            dietType = DietType.VEG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 50, "5 Pcs"),
                PortionPrice(PortionType.FULL, 100, "10 Pcs"),
                PortionPrice(PortionType.FULL_FRY, 100, "10 Pcs Fry")
            ),
            descriptionHindi = "चटपटे चिल्ली सॉस, शिमला मिर्च और प्याज में टॉस किए हुए मोमोज",
            descriptionEnglish = "Crispy momos tossed in spicy chilli garlic sauce with bell peppers & onions",
            imageRes = R.drawable.category_momos
        ),
        MenuItem(
            id = "momo_kurkure",
            nameHindi = "कुरकुरे मोमोज",
            nameEnglish = "Kurkure Momos",
            category = MenuCategory.MOMOS,
            dietType = DietType.VEG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 50, "5 Pcs"),
                PortionPrice(PortionType.FULL, 100, "10 Pcs"),
                PortionPrice(PortionType.FULL_FRY, 100, "10 Pcs Fry")
            ),
            descriptionHindi = "सुपर क्रिस्पी और कुरकुरी कोटिंग वाले वेज मोमोज",
            descriptionEnglish = "Extra crispy crunchy coated veg momos fried to golden perfection",
            isBestseller = true,
            imageRes = R.drawable.category_momos
        ),
        MenuItem(
            id = "momo_kurkure_paneer",
            nameHindi = "कुरकुरे पनीर मोमोज",
            nameEnglish = "Kurkure Paneer Momos",
            category = MenuCategory.MOMOS,
            dietType = DietType.VEG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 80, "5 Pcs"),
                PortionPrice(PortionType.FULL, 150, "10 Pcs"),
                PortionPrice(PortionType.FULL_FRY, 150, "10 Pcs Fry")
            ),
            descriptionHindi = "स्पेशल कुरकुरी कोटिंग में फ्रेश पनीर मोमोज (नया)",
            descriptionEnglish = "Crunchy crispy coated paneer stuffed royal momos",
            isNew = true,
            imageRes = R.drawable.category_momos
        ),
        MenuItem(
            id = "momo_gravy",
            nameHindi = "ग्रेवी मोमोज",
            nameEnglish = "Gravy Momos",
            category = MenuCategory.MOMOS,
            dietType = DietType.VEG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 50, "5 Pcs"),
                PortionPrice(PortionType.FULL, 100, "10 Pcs"),
                PortionPrice(PortionType.FULL_FRY, 100, "10 Pcs Fry")
            ),
            descriptionHindi = "रिच क्रीमी और चटपटी ग्रेवी में डूबे हुए गरमा-गरम मोमोज",
            descriptionEnglish = "Momos submerged in rich, savory and creamy spicy gravy sauce",
            imageRes = R.drawable.category_momos
        ),
        MenuItem(
            id = "momo_gravy_paneer",
            nameHindi = "ग्रेवी मोमोज पनीर",
            nameEnglish = "Gravy Paneer Momos",
            category = MenuCategory.MOMOS,
            dietType = DietType.VEG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 80, "5 Pcs"),
                PortionPrice(PortionType.FULL, 150, "10 Pcs"),
                PortionPrice(PortionType.FULL_FRY, 150, "10 Pcs Fry")
            ),
            descriptionHindi = "शाही मखमली ग्रेवी में पनीर मोमोज (नया)",
            descriptionEnglish = "Paneer momos cooked in rich royal buttery masala gravy",
            isNew = true,
            imageRes = R.drawable.category_momos
        ),
        MenuItem(
            id = "momo_chicken",
            nameHindi = "चिकन मोमोज",
            nameEnglish = "Chicken Momos",
            category = MenuCategory.MOMOS,
            dietType = DietType.NON_VEG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 50, "5 Pcs"),
                PortionPrice(PortionType.FULL, 100, "10 Pcs"),
                PortionPrice(PortionType.FULL_FRY, 120, "10 Pcs Fry")
            ),
            descriptionHindi = "रसदार रसीले चिकन कीमा और हर्ब्स से भरे नॉन-वेज मोमोज",
            descriptionEnglish = "Juicy minced chicken infused with herbs & spices in soft dumpling skin",
            isBestseller = true,
            imageRes = R.drawable.category_momos
        ),
        MenuItem(
            id = "momo_chicken_paneer",
            nameHindi = "चिकन पनीर मोमोज",
            nameEnglish = "Chicken Paneer Momos",
            category = MenuCategory.MOMOS,
            dietType = DietType.NON_VEG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 30, "5 Pcs"),
                PortionPrice(PortionType.FULL, 140, "10 Pcs"),
                PortionPrice(PortionType.FULL_FRY, 140, "10 Pcs Fry")
            ),
            descriptionHindi = "चिकन और पनीर का लाजवाब फ्यूजन कॉम्बो (नया)",
            descriptionEnglish = "Special blend of juicy chicken and tender paneer stuffing",
            isNew = true,
            imageRes = R.drawable.category_momos
        ),
        MenuItem(
            id = "momo_veg_manchurian",
            nameHindi = "वेज मंचूरियन",
            nameEnglish = "Veg Manchurian",
            category = MenuCategory.MOMOS,
            dietType = DietType.VEG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 50),
                PortionPrice(PortionType.FULL, 150),
                PortionPrice(PortionType.FULL_FRY, 140)
            ),
            descriptionHindi = "स्वादिष्ट वेज बॉल्स मसालेदार मंचूरियन सॉस में",
            descriptionEnglish = "Vegetable dumplings in savory dark soy & garlic Manchurian gravy",
            imageRes = R.drawable.category_momos
        ),

        // ROLLS
        MenuItem(
            id = "roll_paneer",
            nameHindi = "पनीर रोल",
            nameEnglish = "Paneer Roll",
            category = MenuCategory.ROLLS,
            dietType = DietType.VEG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 50),
                PortionPrice(PortionType.FULL, 90)
            ),
            descriptionHindi = "मसालेदार पनीर टिक्का, कुरकुरी प्याज और सॉस से भरा लच्छा रोल (नया)",
            descriptionEnglish = "Spicy marinated cottage cheese with onions & mint sauce wrapped in crispy paratha",
            isBestseller = true,
            isNew = true,
            imageRes = R.drawable.category_rolls
        ),
        MenuItem(
            id = "roll_plain",
            nameHindi = "प्लेन रोल",
            nameEnglish = "Plain Veg Roll",
            category = MenuCategory.ROLLS,
            dietType = DietType.VEG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 30),
                PortionPrice(PortionType.FULL, 60)
            ),
            descriptionHindi = "चटपटी वेज फिलिंग और सॉस के साथ क्रिस्पी रोल",
            descriptionEnglish = "Crispy paratha wrap stuffed with sauteed vegetables & tangy sauces",
            imageRes = R.drawable.category_rolls
        ),
        MenuItem(
            id = "roll_egg",
            nameHindi = "अण्डा रोल",
            nameEnglish = "Egg Roll",
            category = MenuCategory.ROLLS,
            dietType = DietType.EGG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 45),
                PortionPrice(PortionType.FULL, 80)
            ),
            descriptionHindi = "अंडे की ऑमलेट लेयर वाला स्ट्रीट स्टाइल कुरकुरा काठी रोल",
            descriptionEnglish = "Street-style egg-layered crispy paratha wrap with onions, lemon & spices",
            isBestseller = true,
            imageRes = R.drawable.category_rolls
        ),
        MenuItem(
            id = "roll_chicken",
            nameHindi = "चिकन रोल",
            nameEnglish = "Chicken Roll",
            category = MenuCategory.ROLLS,
            dietType = DietType.NON_VEG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 60),
                PortionPrice(PortionType.FULL, 120)
            ),
            descriptionHindi = "मसालेदार भुना चिकन टुकड़ों से भरा स्वादिष्ट काठी रोल",
            descriptionEnglish = "Succulent roasted chicken chunks spiced with desi masala in flaky wrap",
            isBestseller = true,
            imageRes = R.drawable.category_rolls
        ),
        MenuItem(
            id = "roll_egg_chicken",
            nameHindi = "अण्डा चिकन रोल",
            nameEnglish = "Egg Chicken Roll",
            category = MenuCategory.ROLLS,
            dietType = DietType.NON_VEG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 70),
                PortionPrice(PortionType.FULL, 140)
            ),
            descriptionHindi = "अंडा और चिकन का डबल धमाका सुपर स्पेशल रोल",
            descriptionEnglish = "Double delight with roasted spiced chicken wrapped inside egg-lined paratha",
            isBestseller = true,
            imageRes = R.drawable.category_rolls
        ),

        // EGG SPECIALS
        MenuItem(
            id = "egg_bhujiya",
            nameHindi = "अण्डा भुजिया",
            nameEnglish = "Egg Bhurji",
            category = MenuCategory.EGG,
            dietType = DietType.EGG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 20),
                PortionPrice(PortionType.FULL, 40)
            ),
            descriptionHindi = "प्याज, टमाटर, हरी मिर्च और देसी मसालों में भुना हुआ अंडा (नया)",
            descriptionEnglish = "Desi scrambled eggs cooked with fresh onions, tomatoes & green chillies",
            isNew = true
        ),
        MenuItem(
            id = "egg_omelette",
            nameHindi = "अण्डा आमलेट",
            nameEnglish = "Egg Omelette",
            category = MenuCategory.EGG,
            dietType = DietType.EGG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 15),
                PortionPrice(PortionType.FULL, 30)
            ),
            descriptionHindi = "गरमा-गरम फूला हुआ आमलेट",
            descriptionEnglish = "Fluffy masala omelette with herbs & black pepper"
        ),
        MenuItem(
            id = "egg_bhujiya_pav",
            nameHindi = "अण्डा भुजिया पाव",
            nameEnglish = "Egg Bhurji Pav",
            category = MenuCategory.EGG,
            dietType = DietType.EGG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 50),
                PortionPrice(PortionType.FULL, 100)
            ),
            descriptionHindi = "बटर में सिके पाव के साथ मसालेदार अण्डा भुजिया (नया)",
            descriptionEnglish = "Spicy desi scrambled eggs served with golden butter toasted pav",
            isNew = true
        ),
        MenuItem(
            id = "egg_bread_omelette",
            nameHindi = "ब्रेड आमलेट",
            nameEnglish = "Bread Omelette",
            category = MenuCategory.EGG,
            dietType = DietType.EGG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 20),
                PortionPrice(PortionType.FULL, 40)
            ),
            descriptionHindi = "बटर ब्रेड के साथ सिका हुआ लजीज आमलेट",
            descriptionEnglish = "Classic toasted bread slices enveloped in savory seasoned omelette"
        ),

        // CHOWMEIN & NOODLES
        MenuItem(
            id = "chow_veg",
            nameHindi = "वेज चाऊमीन",
            nameEnglish = "Veg Chowmein",
            category = MenuCategory.CHOWMEIN,
            dietType = DietType.VEG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 30),
                PortionPrice(PortionType.FULL, 60)
            ),
            descriptionHindi = "सब्जियों और देसी मसालों में टॉस की हुई स्ट्रीट स्टाइल चाऊमीन",
            descriptionEnglish = "Street style stir fried noodles with crunchy veggies & aromatic sauces",
            isBestseller = true,
            imageRes = R.drawable.category_noodles
        ),
        MenuItem(
            id = "chow_paneer",
            nameHindi = "पनीर चाऊमीन",
            nameEnglish = "Paneer Chowmein",
            category = MenuCategory.CHOWMEIN,
            dietType = DietType.VEG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 50),
                PortionPrice(PortionType.FULL, 100)
            ),
            descriptionHindi = "फ्रेश पनीर क्यूब्स के साथ बनाई गई खास चाऊमीन",
            descriptionEnglish = "Wok tossed chowmein packed with fresh paneer cubes and veggies",
            imageRes = R.drawable.category_noodles
        ),
        MenuItem(
            id = "chow_hakka",
            nameHindi = "वेज हक्का नूडल्स",
            nameEnglish = "Veg Hakka Noodles",
            category = MenuCategory.CHOWMEIN,
            dietType = DietType.VEG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 50),
                PortionPrice(PortionType.FULL, 100)
            ),
            descriptionHindi = "चाइनीज स्टाइल पतले वेज हक्का नूडल्स (नया)",
            descriptionEnglish = "Authentic Hakka noodles tossed with julienne vegetables",
            isNew = true,
            imageRes = R.drawable.category_noodles
        ),
        MenuItem(
            id = "chow_chilli_garlic",
            nameHindi = "चिल्ली गार्लिक नूडल्स",
            nameEnglish = "Chilli Garlic Noodles",
            category = MenuCategory.CHOWMEIN,
            dietType = DietType.VEG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 50),
                PortionPrice(PortionType.FULL, 100)
            ),
            descriptionHindi = "लहसुन और तीखी लाल मिर्च के स्वाद में झन्नाटेदार नूडल्स (नया)",
            descriptionEnglish = "Fiery wok noodles tossed with burnt garlic & red chilli paste",
            isNew = true,
            imageRes = R.drawable.category_noodles
        ),
        MenuItem(
            id = "chow_egg",
            nameHindi = "अण्डा चाऊमीन",
            nameEnglish = "Egg Chowmein",
            category = MenuCategory.CHOWMEIN,
            dietType = DietType.EGG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 40),
                PortionPrice(PortionType.FULL, 80)
            ),
            descriptionHindi = "अंडे के छोटे-छोटे टुकड़ों और सब्जियों के साथ बनी चाऊमीन",
            descriptionEnglish = "Scrambled egg bits and veggies tossed with long stir-fry noodles",
            imageRes = R.drawable.category_noodles
        ),
        MenuItem(
            id = "chow_chicken",
            nameHindi = "चिकन चाऊमीन",
            nameEnglish = "Chicken Chowmein",
            category = MenuCategory.CHOWMEIN,
            dietType = DietType.NON_VEG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 50),
                PortionPrice(PortionType.FULL, 100)
            ),
            descriptionHindi = "रसदार चिकन के साथ भुनी हुई लजीज चाऊमीन",
            descriptionEnglish = "Shredded chicken pieces tossed in wok with savoury noodles",
            isBestseller = true,
            imageRes = R.drawable.category_noodles
        ),

        // BURGERS
        MenuItem(
            id = "burger_plain",
            nameHindi = "प्लेन बर्गर",
            nameEnglish = "Plain Veg Burger",
            category = MenuCategory.BURGER,
            dietType = DietType.VEG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 30),
                PortionPrice(PortionType.FULL, 60)
            ),
            descriptionHindi = "क्रिस्पी वेज टिक्की, लेट्यूस, प्याज और स्पेशल बर्गर सॉस",
            descriptionEnglish = "Crisp potato-veggie patty with sliced onions & tangy burger sauce",
            imageRes = R.drawable.category_burger
        ),
        MenuItem(
            id = "burger_paneer",
            nameHindi = "पनीर बर्गर",
            nameEnglish = "Paneer Burger",
            category = MenuCategory.BURGER,
            dietType = DietType.VEG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 40),
                PortionPrice(PortionType.FULL, 90)
            ),
            descriptionHindi = "मसालेदार पनीर पैटी और क्रीमी मेयो के साथ लोडेड बर्गर",
            descriptionEnglish = "Crispy grilled paneer slab burger with fresh veggies and mayonnaise",
            isBestseller = true,
            imageRes = R.drawable.category_burger
        ),
        MenuItem(
            id = "burger_chicken",
            nameHindi = "चिकन बर्गर",
            nameEnglish = "Chicken Burger",
            category = MenuCategory.BURGER,
            dietType = DietType.NON_VEG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 50),
                PortionPrice(PortionType.FULL, 100)
            ),
            descriptionHindi = "कुरकुरी चिकन पैटी और मेल्टेड सॉस का लाजवाब स्वाद",
            descriptionEnglish = "Juicy golden fried chicken patty burger with zesty sauces",
            isBestseller = true,
            imageRes = R.drawable.category_burger
        ),
        MenuItem(
            id = "burger_omelette",
            nameHindi = "आमलेट बर्गर",
            nameEnglish = "Omelette Burger",
            category = MenuCategory.BURGER,
            dietType = DietType.EGG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 30),
                PortionPrice(PortionType.FULL, 60)
            ),
            descriptionHindi = "गरमा-गरम ऑमलेट की लेयर वाला स्वादिष्ट बर्गर (नया)",
            descriptionEnglish = "Fluffy masala omelette layered inside toasted sesame buns",
            isNew = true,
            imageRes = R.drawable.category_burger
        ),
        MenuItem(
            id = "burger_kurkure",
            nameHindi = "कुरकुरे बर्गर",
            nameEnglish = "Kurkure Burger",
            category = MenuCategory.BURGER,
            dietType = DietType.VEG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 50),
                PortionPrice(PortionType.FULL, 100)
            ),
            descriptionHindi = "सुपर क्रंची कुरकुरी पैटी वाला स्पेशल मोमोज किंग बर्गर",
            descriptionEnglish = "Extra crispy crunch patty burger topped with spicy secret dressing",
            imageRes = R.drawable.category_burger
        ),

        // SOUTH INDIAN
        MenuItem(
            id = "south_idli",
            nameHindi = "इटली",
            nameEnglish = "Steamed Idli (Sambhar/Chutney)",
            category = MenuCategory.SOUTH_INDIAN,
            dietType = DietType.VEG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 30, "2 Pcs"),
                PortionPrice(PortionType.FULL, 60, "4 Pcs")
            ),
            descriptionHindi = "मुलायम गरम इडली, नारियल चटनी और सांभर के साथ (नया)",
            descriptionEnglish = "Soft and spongy steamed rice idlis served with coconut chutney & sambhar",
            isNew = true
        ),

        // MAGGI
        MenuItem(
            id = "maggi_plain",
            nameHindi = "प्लेन मैगी",
            nameEnglish = "Plain Classic Maggi",
            category = MenuCategory.MAGGI,
            dietType = DietType.VEG,
            prices = listOf(
                PortionPrice(PortionType.STANDARD, 40)
            ),
            descriptionHindi = "सदाबहार 2 मिनट वाली गरमा-गरम क्लासिक मैगी",
            descriptionEnglish = "Classic comfort instant noodles cooked with traditional seasoning"
        ),
        MenuItem(
            id = "maggi_paneer",
            nameHindi = "पनीर मैगी",
            nameEnglish = "Paneer Maggi",
            category = MenuCategory.MAGGI,
            dietType = DietType.VEG,
            prices = listOf(
                PortionPrice(PortionType.STANDARD, 80)
            ),
            descriptionHindi = "फ्रेश पनीर और सब्जियों के साथ पकी हुई रिच मैगी",
            descriptionEnglish = "Delicious Maggi noodles enriched with fresh paneer cubes & spices"
        ),
        MenuItem(
            id = "maggi_cheese_butter",
            nameHindi = "मैगी चीज बटर",
            nameEnglish = "Cheese Butter Maggi",
            category = MenuCategory.MAGGI,
            dietType = DietType.VEG,
            prices = listOf(
                PortionPrice(PortionType.STANDARD, 80)
            ),
            descriptionHindi = "अमूल बटर और मेल्टेड चीज से लबालब मखमली मैगी (नया)",
            descriptionEnglish = "Loaded with melted creamy cheese and rich butter (New)",
            isNew = true,
            isBestseller = true
        ),
        MenuItem(
            id = "maggi_egg",
            nameHindi = "अण्डा मैगी",
            nameEnglish = "Egg Maggi",
            category = MenuCategory.MAGGI,
            dietType = DietType.EGG,
            prices = listOf(
                PortionPrice(PortionType.STANDARD, 80)
            ),
            descriptionHindi = "भुने हुए अंडे के साथ चटपटी मैगी (नया)",
            descriptionEnglish = "Maggi noodles tossed with scrambled spiced egg",
            isNew = true
        ),

        // SANDWICHES
        MenuItem(
            id = "sandwich_paneer_butter_cheese",
            nameHindi = "सैंडविच पनीर बटर चीज",
            nameEnglish = "Paneer Butter Cheese Sandwich",
            category = MenuCategory.SANDWICH,
            dietType = DietType.VEG,
            prices = listOf(
                PortionPrice(PortionType.STANDARD, 80)
            ),
            descriptionHindi = "पनीर, अमूल बटर और मेल्टेड मोजरेला चीज से भरा ग्रिल्ड सैंडविच",
            descriptionEnglish = "Loaded gourmet grilled sandwich with paneer, butter and overflowing cheese",
            isBestseller = true
        ),
        MenuItem(
            id = "sandwich_plain",
            nameHindi = "प्लेन सैंडविच",
            nameEnglish = "Plain Veg Sandwich",
            category = MenuCategory.SANDWICH,
            dietType = DietType.VEG,
            prices = listOf(
                PortionPrice(PortionType.STANDARD, 50)
            ),
            descriptionHindi = "खीरा, टमाटर, प्याज और हरी चटनी वाला क्रिस्पी सैंडविच",
            descriptionEnglish = "Crisp toasted sandwich filled with fresh garden veggies & mint spread"
        ),
        MenuItem(
            id = "sandwich_paneer",
            nameHindi = "पनीर सैंडविच",
            nameEnglish = "Paneer Sandwich",
            category = MenuCategory.SANDWICH,
            dietType = DietType.VEG,
            prices = listOf(
                PortionPrice(PortionType.STANDARD, 70)
            ),
            descriptionHindi = "मसालेदार पनीर फिलिंग से भरपूर ग्रिल्ड सैंडविच",
            descriptionEnglish = "Tender spiced cottage cheese stuffing grilled between golden slices"
        ),
        MenuItem(
            id = "sandwich_cheese_butter",
            nameHindi = "चीज बटर सैंडविच",
            nameEnglish = "Cheese Butter Sandwich",
            category = MenuCategory.SANDWICH,
            dietType = DietType.VEG,
            prices = listOf(
                PortionPrice(PortionType.STANDARD, 70)
            ),
            descriptionHindi = "मेल्टेड चीज और मक्खन का स्वर्गीय स्वाद",
            descriptionEnglish = "Pure indulgence of golden toasted butter bread and rich gooey cheese"
        ),
        MenuItem(
            id = "sandwich_chicken",
            nameHindi = "चिकन सैंडविच",
            nameEnglish = "Chicken Sandwich",
            category = MenuCategory.SANDWICH,
            dietType = DietType.NON_VEG,
            prices = listOf(
                PortionPrice(PortionType.STANDARD, 80)
            ),
            descriptionHindi = "भुने हुए चिकन, म्योनीज और मसालों से बना ग्रिल्ड सैंडविच",
            descriptionEnglish = "Juicy chicken bits seasoned with spices & mayonnaise grilled to perfection",
            isBestseller = true
        ),
        MenuItem(
            id = "sandwich_garlic_cheese",
            nameHindi = "गार्लिक चीज सैंडविच",
            nameEnglish = "Garlic Cheese Sandwich",
            category = MenuCategory.SANDWICH,
            dietType = DietType.VEG,
            prices = listOf(
                PortionPrice(PortionType.STANDARD, 70)
            ),
            descriptionHindi = "गार्लिक बटर और चीज का क्रिस्पी ग्रिल कॉम्बिनेशन (नया)",
            descriptionEnglish = "Toasted garlic herb butter with oozing warm cheese (New)",
            isNew = true
        ),

        // PASTA
        MenuItem(
            id = "pasta_veg",
            nameHindi = "वेज पास्ता",
            nameEnglish = "Veg Pasta",
            category = MenuCategory.PASTA,
            dietType = DietType.VEG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 60),
                PortionPrice(PortionType.FULL, 120)
            ),
            descriptionHindi = "रेड सॉस व सब्जियों में पका हुआ स्वादिष्ट पेन्ने पास्ता",
            descriptionEnglish = "Penne pasta cooked in tangy Italian red tomato sauce with bell peppers"
        ),
        MenuItem(
            id = "pasta_paneer",
            nameHindi = "पनीर पास्ता",
            nameEnglish = "Paneer Pasta",
            category = MenuCategory.PASTA,
            dietType = DietType.VEG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 50),
                PortionPrice(PortionType.FULL, 100)
            ),
            descriptionHindi = "पनीर के टुकड़ों के साथ क्रीमी सॉस पास्ता",
            descriptionEnglish = "Cottage cheese cubes tossed in savory seasoned pasta sauce"
        ),
        MenuItem(
            id = "pasta_chicken",
            nameHindi = "चिकन पास्ता",
            nameEnglish = "Chicken Pasta",
            category = MenuCategory.PASTA,
            dietType = DietType.NON_VEG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 60),
                PortionPrice(PortionType.FULL, 120)
            ),
            descriptionHindi = "मसालेदार चिकन टुकड़ों के साथ रिच पास्ता",
            descriptionEnglish = "Tender spiced chicken pieces folded into savory pasta sauce"
        ),
        MenuItem(
            id = "pasta_fried",
            nameHindi = "फ्लाईड पास्ता",
            nameEnglish = "Fried Crispy Pasta",
            category = MenuCategory.PASTA,
            dietType = DietType.VEG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 70),
                PortionPrice(PortionType.FULL, 140)
            ),
            descriptionHindi = "चाइनीज वोक में फ्राइड स्पेशल क्रिस्पी पास्ता",
            descriptionEnglish = "Crispy stir fried pasta tossed with street style spices and herbs"
        ),

        // FRIED RICE
        MenuItem(
            id = "rice_paneer",
            nameHindi = "पनीर फ्राइड राइस",
            nameEnglish = "Paneer Fried Rice",
            category = MenuCategory.RICE,
            dietType = DietType.VEG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 60),
                PortionPrice(PortionType.FULL, 120)
            ),
            descriptionHindi = "पनीर क्यूब्स, गाजर, बीन्स और मसालों में भुना बासमती चावल",
            descriptionEnglish = "Fragrant rice wok tossed with paneer, vegetables & aromatic herbs"
        ),
        MenuItem(
            id = "rice_veg",
            nameHindi = "वेज फ्राइड राइस",
            nameEnglish = "Veg Fried Rice",
            category = MenuCategory.RICE,
            dietType = DietType.VEG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 40),
                PortionPrice(PortionType.FULL, 80)
            ),
            descriptionHindi = "ताजी सब्जियों से भरपूर क्लासिक फ्राइड राइस",
            descriptionEnglish = "Stir fried long-grain rice tossed with assorted crisp vegetables"
        ),
        MenuItem(
            id = "rice_egg",
            nameHindi = "अण्डा फ्राइड राइस",
            nameEnglish = "Egg Fried Rice",
            category = MenuCategory.RICE,
            dietType = DietType.EGG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 60),
                PortionPrice(PortionType.FULL, 120)
            ),
            descriptionHindi = "अंडे की भुर्जी और सब्जियों के साथ वोक में भुना चावल",
            descriptionEnglish = "Golden scrambled eggs and greens tossed with fragrant rice"
        ),
        MenuItem(
            id = "rice_manchurian",
            nameHindi = "मंचूरियन फ्राइड राइस",
            nameEnglish = "Manchurian Fried Rice",
            category = MenuCategory.RICE,
            dietType = DietType.VEG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 60),
                PortionPrice(PortionType.FULL, 120)
            ),
            descriptionHindi = "मंचूरियन बॉल्स और ग्रेवी के साथ फ्राइड राइस का परफेक्ट कॉम्बो",
            descriptionEnglish = "Fried rice served alongside savory Manchurian balls in rich sauce"
        ),
        MenuItem(
            id = "rice_chicken",
            nameHindi = "चिकन फ्राइड राइस",
            nameEnglish = "Chicken Fried Rice",
            category = MenuCategory.RICE,
            dietType = DietType.NON_VEG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 80),
                PortionPrice(PortionType.FULL, 150)
            ),
            descriptionHindi = "चिकन के रसीले टुकड़ों के साथ स्पेशल फ्राइड राइस (नया)",
            descriptionEnglish = "Shredded chicken and spiced long grains wok tossed to perfection (New)",
            isNew = true,
            isBestseller = true
        ),
        MenuItem(
            id = "rice_schezwan",
            nameHindi = "शेजवान राइस",
            nameEnglish = "Schezwan Rice",
            category = MenuCategory.RICE,
            dietType = DietType.VEG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 60),
                PortionPrice(PortionType.FULL, 120)
            ),
            descriptionHindi = "तीखी और चटपटी शेजवान सॉस में बना चाइनीज फ्राइड राइस",
            descriptionEnglish = "Spicy wok fried rice in fiery Schezwan chilli garlic sauce"
        ),

        // POPCORN
        MenuItem(
            id = "popcorn_plain",
            nameHindi = "पॉपकॉर्न प्लेन",
            nameEnglish = "Plain Butter Popcorn",
            category = MenuCategory.POPCORN,
            dietType = DietType.VEG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 15),
                PortionPrice(PortionType.FULL, 30)
            ),
            descriptionHindi = "गरमा-गरम ताजा बना हुआ सादा पॉपकॉर्न",
            descriptionEnglish = "Freshly popped warm salted popcorn"
        ),
        MenuItem(
            id = "popcorn_masala",
            nameHindi = "पॉपकॉर्न मसाला",
            nameEnglish = "Masala Popcorn",
            category = MenuCategory.POPCORN,
            dietType = DietType.VEG,
            prices = listOf(
                PortionPrice(PortionType.HALF, 30),
                PortionPrice(PortionType.FULL, 60)
            ),
            descriptionHindi = "चटपटे चाट मसाले और बटर से कोटेड क्रंची पॉपकॉर्न (नया)",
            descriptionEnglish = "Crunchy popcorn dusted with tangy desi chatpata masala (New)",
            isNew = true
        ),

        // SPECIAL PARTY & BULK ORDER
        MenuItem(
            id = "special_party_order",
            nameHindi = "विशेष पार्टी / बल्क ऑर्डर (₹120/Kg)",
            nameEnglish = "Special Custom Party Order (Making ₹120/Kg)",
            category = MenuCategory.SPECIAL_PARTY,
            dietType = DietType.NON_VEG,
            prices = listOf(
                PortionPrice(PortionType.STANDARD, 120, "प्रति किलो चार्ज")
            ),
            descriptionHindi = "हमारे यहाँ किसी भी प्रकार की वेज/नॉन वेज अपने पसंद के हिसाब से स्पेशल ऑर्डर पर बनाई जाती है (बिरयानी, चिल्ली कबाब, चिकन पकोड़ा, चिकन फ्राई, हांडी मटन, मटर पनीर, मटन दो प्याजा इत्यादि) - चार्ज ₹120 प्रति किलो",
            descriptionEnglish = "Custom large party dishes prepared as per your taste: Biryani, Chilli Kebab, Chicken Pakoda, Chicken Fry, Handi Mutton, Matar Paneer, Mutton Do Pyaza & more @ ₹120/Kg making charge"
        )
    )

    val scheduleTimings = listOf(
        ScheduleTiming(
            id = "online",
            titleHindi = "ऑनलाइन ऑर्डर्स (होम डिलीवरी)",
            titleEnglish = "Online Delivery Orders",
            timeRange = "10:00 AM – 5:00 PM",
            timeHindi = "सुबह 10:00 बजे से शाम 5:00 बजे तक",
            locationHindi = "घर बैठे आसानी से गरमा-गरम ऑर्डर करें",
            locationEnglish = "Home Delivery to your doorstep",
            isActiveNow = true
        ),
        ScheduleTiming(
            id = "padoli",
            titleHindi = "पड़ोली चौराहा (दुकान)",
            titleEnglish = "Padoli Chauraha (Main Shop)",
            timeRange = "5:00 PM – 8:00 PM",
            timeHindi = "शाम 5:00 बजे से रात 8:00 बजे तक",
            locationHindi = "पड़ोली चौराहा, गोला बाजार",
            locationEnglish = "Padoli Chauraha, Gola Bazar",
            isActiveNow = false
        ),
        ScheduleTiming(
            id = "golachand",
            titleHindi = "गोला चंद चौराहा (स्टॉल/काउंटर)",
            titleEnglish = "Gola Chand Chauraha (Stall)",
            timeRange = "8:00 PM – 10:00 PM",
            timeHindi = "रात 8:00 बजे से रात 10:00 बजे तक",
            locationHindi = "गोला चंद चौराहा, गोला बाजार",
            locationEnglish = "Gola Chand Chauraha, Gola Bazar",
            isActiveNow = false
        )
    )
}

data class ScheduleTiming(
    val id: String,
    val titleHindi: String,
    val titleEnglish: String,
    val timeRange: String,
    val timeHindi: String,
    val locationHindi: String,
    val locationEnglish: String,
    val isActiveNow: Boolean
)
