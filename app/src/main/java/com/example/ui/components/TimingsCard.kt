package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.DeliveryDining
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.BrandBlack
import com.example.ui.theme.BrandDarkBorder
import com.example.ui.theme.BrandDarkCard
import com.example.ui.theme.BrandGold
import com.example.ui.theme.BrandGoldDark
import com.example.ui.theme.BrandGoldLight
import com.example.ui.theme.BrandRed
import com.example.ui.theme.BrandRedDark
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.viewmodel.Language

@Composable
fun TimingsCard(
    language: Language,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = BrandDarkCard),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, BrandDarkBorder, RoundedCornerShape(16.dp))
            .testTag("timings_schedule_card")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Announcement banner
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(BrandRedDark, BrandRed, BrandRedDark)
                        )
                    )
                    .padding(vertical = 8.dp, horizontal = 12.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        imageVector = Icons.Default.Campaign,
                        contentDescription = null,
                        tint = BrandGoldLight,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (language == Language.HINDI)
                            "खुशखबरी! आपकी सेवा में अब पूरे दिन हाजिर हैं!"
                        else
                            "Good News! Now Serving You All Day Long!",
                        color = Color.White,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = if (language == Language.HINDI)
                    "समय सारणी व स्थान (Schedule & Locations):"
                else
                    "Operating Hours & Service Points:",
                color = BrandGoldLight,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Timing Item 1: Online Orders
            ScheduleItemRow(
                icon = Icons.Default.DeliveryDining,
                iconBg = Color(0xFF2E7D32),
                title = if (language == Language.HINDI) "ऑनलाइन ऑर्डर्स (होम डिलीवरी)" else "Online Orders (Home Delivery)",
                time = if (language == Language.HINDI) "सुबह 10:00 बजे से शाम 5:00 बजे तक" else "10:00 AM – 5:00 PM",
                detail = if (language == Language.HINDI) "घर बैठे आसानी से गरमा-गरम ऑर्डर करें" else "Hot & fresh food delivered to your door",
                isHighlighted = true
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Timing Item 2: Padoli Chauraha (Shop)
            ScheduleItemRow(
                icon = Icons.Default.Storefront,
                iconBg = BrandRed,
                title = if (language == Language.HINDI) "पड़ोली चौराहा (दुकान)" else "Padoli Chauraha (Main Shop)",
                time = if (language == Language.HINDI) "शाम 5:00 बजे से रात 8:00 बजे तक" else "5:00 PM – 8:00 PM",
                detail = if (language == Language.HINDI) "पड़ोली चौराहा, गोला बाजार (डाइन-इन / टेकअवे)" else "Padoli Chauraha, Gola Bazar (Dine-in / Takeaway)",
                isHighlighted = false
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Timing Item 3: Gola Chand Chauraha (Stall)
            ScheduleItemRow(
                icon = Icons.Default.Schedule,
                iconBg = BrandGoldDark,
                title = if (language == Language.HINDI) "गोला चंद चौराहा (स्टॉल/काउंटर)" else "Gola Chand Chauraha (Stall/Counter)",
                time = if (language == Language.HINDI) "रात 8:00 बजे से रात 10:00 बजे तक" else "8:00 PM – 10:00 PM",
                detail = if (language == Language.HINDI) "गोला चंद चौराहा, गोला बाजार" else "Gola Chand Chauraha, Gola Bazar",
                isHighlighted = false
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Tagline banner
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(BrandGold.copy(alpha = 0.15f))
                    .padding(vertical = 6.dp, horizontal = 10.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (language == Language.HINDI)
                        "⭐ स्वाद वही, भरोसा नया! — आज ही सेवा का मौका दें! ⭐"
                    else
                        "⭐ Same Great Taste, Renewed Trust! ⭐",
                    color = BrandGoldLight,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
private fun ScheduleItemRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    iconBg: Color,
    title: String,
    time: String,
    detail: String,
    isHighlighted: Boolean
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(if (isHighlighted) BrandGold.copy(alpha = 0.08f) else Color.Transparent)
            .padding(6.dp)
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(iconBg),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(20.dp)
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                color = TextPrimary,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = time,
                color = BrandGold,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = detail,
                color = TextSecondary,
                fontSize = 11.sp
            )
        }
    }
}
