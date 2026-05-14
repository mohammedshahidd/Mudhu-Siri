package com.madhusiri.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.madhusiri.app.ui.theme.BeeBlack
import com.madhusiri.app.ui.theme.HoneyGold
import com.madhusiri.app.ui.theme.NatureGreen
import com.madhusiri.app.ui.theme.SurfaceWhite

data class BeeFriendlyTip(
    val title: String,
    val description: String,
    val category: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BeeFriendlyTipsScreen(onNavigateBack: () -> Unit) {
    val tips = listOf(
        BeeFriendlyTip(
            "Spray During Evening Hours",
            "Bees are most active between 8 AM - 5 PM. Spray pesticides after 6 PM when bees have returned to their hives.",
            "Timing"
        ),
        BeeFriendlyTip(
            "Use Bee-Safe Pesticides",
            "Neem oil, Spinosad, and Bt (Bacillus thuringiensis) are safer for bees compared to neonicotinoids and organophosphates.",
            "Safe Pesticides"
        ),
        BeeFriendlyTip(
            "Notify Beekeepers Before Spraying",
            "Always alert nearby beekeepers at least 24 hours before spraying. Use the Spray Alert feature in this app!",
            "Communication"
        ),
        BeeFriendlyTip(
            "Avoid Spraying on Blooming Crops",
            "When crops are in bloom, bees visit frequently. Avoid spraying during the flowering period to protect pollinators.",
            "Timing"
        ),
        BeeFriendlyTip(
            "Plant Bee-Friendly Borders",
            "Plant sunflowers, mustard, and wildflowers along field borders. These provide additional forage for bees.",
            "Habitat"
        ),
        BeeFriendlyTip(
            "Provide Clean Water Sources",
            "Place shallow water containers with pebbles near fields. Bees need water, especially during summer months.",
            "Habitat"
        ),
        BeeFriendlyTip(
            "Close Hives During Spray Alerts",
            "When you receive a spray alert, close your hive entrances for 4 hours. Use a wet cloth to keep the hive cool.",
            "Beekeeping"
        ),
        BeeFriendlyTip(
            "Avoid Dust Formulations",
            "Dust-based pesticides are more harmful to bees than liquid sprays. Prefer granular or liquid formulations.",
            "Safe Pesticides"
        ),
        BeeFriendlyTip(
            "Maintain Buffer Zones",
            "Keep a 50-meter buffer zone between spray areas and hive locations. This reduces bee exposure significantly.",
            "Practices"
        ),
        BeeFriendlyTip(
            "Support Integrated Pest Management",
            "Use biological pest control methods first. Chemical sprays should be the last resort in IPM practices.",
            "Practices"
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Bee-Friendly Tips") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = BeeBlack)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = NatureGreen,
                    titleContentColor = SurfaceWhite
                )
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    "Safe Practices for Bees & Farmers",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = NatureGreen
                )
                Spacer(modifier = Modifier.height(4.dp))
            }

            items(tips) { tip ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Card(
                            shape = RoundedCornerShape(6.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = when (tip.category) {
                                    "Safe Pesticides" -> NatureGreen.copy(alpha = 0.1f)
                                    "Timing" -> HoneyGold.copy(alpha = 0.15f)
                                    "Communication" -> MaterialTheme.colorScheme.error.copy(alpha = 0.1f)
                                    "Habitat" -> NatureGreen.copy(alpha = 0.15f)
                                    else -> HoneyGold.copy(alpha = 0.1f)
                                }
                            )
                        ) {
                            Text(
                                tip.category,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            tip.title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            tip.description,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
