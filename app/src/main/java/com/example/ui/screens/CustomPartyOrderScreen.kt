package com.example.ui.screens

import android.content.Intent
import android.net.Uri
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.BrandBlack
import com.example.ui.theme.BrandDarkBorder
import com.example.ui.theme.BrandDarkCard
import com.example.ui.theme.BrandDarkSurface
import com.example.ui.theme.BrandGold
import com.example.ui.theme.BrandGoldDark
import com.example.ui.theme.BrandGoldLight
import com.example.ui.theme.BrandRed
import com.example.ui.theme.BrandRedDark
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.viewmodel.Language

@Composable
fun CustomPartyOrderScreen(
    language: Language,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    val popularDishes = listOf(
        "दम बिरयानी (Veg / Chicken Biryani)",
        "हांडी मटन (Handi Mutton)",
        "मटन दो प्याजा (Mutton Do Pyaza)",
        "चिकन पकोड़ा (Chicken Pakoda)",
        "चिकन फ्राई (Chicken Fry)",
        "चिल्ली कबाब (Chilli Kebab)",
        "शाही मटर पनीर (Matar Paneer)",
        "कढ़ाई चिकन (Kadhai Chicken)",
        "पनीर टिक्का मसाला (Paneer Tikka)"
    )

    var selectedDish by remember { mutableStateOf(popularDishes.first()) }
    var weightInKg by remember { mutableIntStateOf(2) }
    var customerName by remember { mutableStateOf("राहुल") }
    var customerPhone by remember { mutableStateOf("9876543210") }
    var specialNote by remember { mutableStateOf("कम तेल, चटपटा देसी स्वाद") }
    var isSubmitted by remember { mutableStateOf(false) }

    val ratePerKg = 120
    val totalMakingCharge = weightInKg * ratePerKg

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(BrandBlack)
            .padding(horizontal = 16.dp)
            .testTag("custom_party_order_screen")
    ) {
        item {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 14.dp)
            ) {
                IconButton(onClick = onBack, modifier = Modifier.testTag("party_order_back_btn")) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = BrandGold
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                Image(
                    painter = painterResource(id = R.drawable.momos_king_logo),
                    contentDescription = "MOMOS KING",
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                )

                Spacer(modifier = Modifier.width(10.dp))

                Column {
                    Text(
                        text = if (language == Language.HINDI) "विशेष पार्टी / बल्क ऑर्डर" else "Custom Party Catering",
                        color = TextPrimary,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "चार्ज: मात्र ₹120 प्रति किलो",
                        color = BrandGold,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // Special Announcement Banner
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = BrandDarkCard),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, BrandGoldDark, RoundedCornerShape(16.dp))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(BrandGold),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.Celebration, contentDescription = null, tint = BrandBlack, modifier = Modifier.size(20.dp))
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "विशेष सुविधा (MOMOS KING Special)",
                                color = BrandGoldLight,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "घर, पार्टी व शादी-विवाह हेतु खास तैयारी",
                                color = TextSecondary,
                                fontSize = 11.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "हमारे यहाँ किसी भी प्रकार की वेज व नॉन-वेज डिश आपके पसंद व स्वाद के अनुसार बनाई जाती है। मेकिंग चार्ज मात्र ₹120 प्रति किलो!",
                        color = TextPrimary,
                        fontSize = 13.sp,
                        lineHeight = 18.sp
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        // Dish selection
        item {
            Text(
                text = "1. व्यंजन चुनें (Select Dish):",
                color = BrandGoldLight,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))

            popularDishes.forEach { dish ->
                val isSelected = selectedDish == dish
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = if (isSelected) BrandDarkSurface else BrandDarkCard,
                    border = androidx.compose.foundation.BorderStroke(
                        width = if (isSelected) 1.5.dp else 1.dp,
                        color = if (isSelected) BrandGold else BrandDarkBorder
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable { selectedDish = dish }
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = dish,
                            color = if (isSelected) Color.White else TextSecondary,
                            fontSize = 13.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                        )
                        if (isSelected) {
                            Icon(Icons.Default.Check, contentDescription = null, tint = BrandGold, modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        // Quantity in Kg
        item {
            Text(
                text = "2. मात्रा (किलो में) चुनें:",
                color = BrandGoldLight,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))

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
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(text = "कुल वजन", color = TextSecondary, fontSize = 12.sp)
                        Text(text = "$weightInKg किलो (Kg)", color = BrandGoldLight, fontSize = 18.sp, fontWeight = FontWeight.Black)
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = { if (weightInKg > 1) weightInKg-- },
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(BrandDarkSurface)
                        ) {
                            Icon(Icons.Default.Remove, contentDescription = null, tint = BrandGold)
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Text(text = "$weightInKg", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)

                        Spacer(modifier = Modifier.width(12.dp))

                        IconButton(
                            onClick = { weightInKg++ },
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(BrandDarkSurface)
                        ) {
                            Icon(Icons.Default.Add, contentDescription = null, tint = BrandGold)
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        // Customer Details
        item {
            Text(
                text = "3. संपर्क जानकारी (Contact Details):",
                color = BrandGoldLight,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))

            Card(
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = BrandDarkCard),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, BrandDarkBorder, RoundedCornerShape(12.dp))
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    OutlinedTextField(
                        value = customerName,
                        onValueChange = { customerName = it },
                        label = { Text("नाम (Name)") },
                        leadingIcon = { Icon(Icons.Default.Person, contentDescription = null, tint = BrandGold) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = BrandDarkSurface,
                            unfocusedContainerColor = BrandDarkSurface,
                            focusedBorderColor = BrandGold,
                            unfocusedBorderColor = BrandDarkBorder,
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary
                        ),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = customerPhone,
                        onValueChange = { customerPhone = it },
                        label = { Text("मोबाइल नंबर (Phone)") },
                        leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null, tint = BrandGold) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = BrandDarkSurface,
                            unfocusedContainerColor = BrandDarkSurface,
                            focusedBorderColor = BrandGold,
                            unfocusedBorderColor = BrandDarkBorder,
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary
                        ),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = specialNote,
                        onValueChange = { specialNote = it },
                        label = { Text("मसाला / स्वाद निर्देश (Spiciness & Taste)") },
                        leadingIcon = { Icon(Icons.Default.Restaurant, contentDescription = null, tint = BrandGold) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = BrandDarkSurface,
                            unfocusedContainerColor = BrandDarkSurface,
                            focusedBorderColor = BrandGold,
                            unfocusedBorderColor = BrandDarkBorder,
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary
                        ),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        // Summary Card & Inquiry Button
        item {
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF26150E)),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, BrandGold, RoundedCornerShape(14.dp))
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(text = "अनुमानित मेकिंग चार्ज ($weightInKg Kg x ₹120):", color = TextSecondary, fontSize = 13.sp)
                        Text(text = "₹$totalMakingCharge", color = BrandGoldLight, fontSize = 17.sp, fontWeight = FontWeight.Black)
                    }

                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "*कच्ची सामग्री (Raw Material) आप उपलब्ध करा सकते हैं या मोमोज किंग द्वारा उचित दर पर ली जा सकती है.",
                        color = TextMuted,
                        fontSize = 11.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    if (isSubmitted) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color(0xFF1B5E20))
                                .padding(10.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = "पूछताछ दर्ज हो गई! मोमोज किंग टीम आपसे संपर्क करेगी.", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        }
                    } else {
                        Button(
                            onClick = {
                                isSubmitted = true
                                val message = "नमस्ते MOMOS KING! मुझे $selectedDish ($weightInKg Kg) का स्पेशल पार्टी ऑर्डर करवाना है। कृपया संपर्क करें। नाम: $customerName, फोन: $customerPhone"
                                val intent = Intent(Intent.ACTION_VIEW).apply {
                                    data = Uri.parse("https://wa.me/919876543210?text=${Uri.encode(message)}")
                                }
                                try { context.startActivity(intent) } catch (_: Exception) {}
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = BrandRed),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Call, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(text = "व्हाट्सएप / कॉल द्वारा बुक करें", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}
