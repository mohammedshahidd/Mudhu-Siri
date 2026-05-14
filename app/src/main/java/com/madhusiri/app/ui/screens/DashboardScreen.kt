package com.madhusiri.app.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.madhusiri.app.ui.theme.AlertRed
import com.madhusiri.app.ui.theme.BeeBlack
import com.madhusiri.app.ui.theme.HoneyDark
import com.madhusiri.app.ui.theme.HoneyGold
import com.madhusiri.app.ui.theme.NatureGreen
import com.madhusiri.app.ui.theme.SuccessGreen
import com.madhusiri.app.ui.theme.SurfaceWhite
import com.madhusiri.app.ui.theme.WaxBrown
import com.madhusiri.app.viewmodel.DashboardViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    onNavigateToMap: () -> Unit,
    onNavigateToAlerts: () -> Unit,
    onNavigateToTips: () -> Unit,
    onNavigateToAddHive: () -> Unit,
    onNavigateToHiveDetail: (Int) -> Unit,
    dashboardViewModel: DashboardViewModel = viewModel()
) {
    val totalHiveLocations by dashboardViewModel.totalHiveLocations.collectAsState(initial = 0)
    val totalColonies by dashboardViewModel.totalColonies.collectAsState(initial = 0)
    val activeAlerts by dashboardViewModel.activeAlertCount.collectAsState(initial = 0)
    val totalHoneyKg by dashboardViewModel.totalHoneyKg.collectAsState(initial = 0.0)
    val healthyHives by dashboardViewModel.healthyHiveCount.collectAsState(initial = 0)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Default.Eco,
                            contentDescription = null,
                            tint = BeeBlack,
                            modifier = Modifier.size(28.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Madhu Siri", fontWeight = FontWeight.Bold)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = HoneyGold,
                    titleContentColor = BeeBlack
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onNavigateToAddHive,
                containerColor = HoneyGold,
                contentColor = BeeBlack
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Hive")
            }
        },
        bottomBar = {
            NavigationBar(containerColor = SurfaceWhite) {
                NavigationBarItem(
                    selected = true,
                    onClick = { },
                    icon = { Icon(Icons.Default.Home, contentDescription = "Dashboard") },
                    label = { Text("Home") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToMap,
                    icon = { Icon(Icons.Default.Map, contentDescription = "Map") },
                    label = { Text("Hive Map") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToAlerts,
                    icon = { Icon(Icons.Default.NotificationsActive, contentDescription = "Alerts") },
                    label = { Text("Alerts") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToTips,
                    icon = { Icon(Icons.Default.Eco, contentDescription = "Tips") },
                    label = { Text("Tips") }
                )
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Alert Banner
            if (activeAlerts > 0) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = AlertRed.copy(alpha = 0.1f))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Default.Warning,
                                contentDescription = null,
                                tint = AlertRed,
                                modifier = Modifier.size(28.dp)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    "$activeAlerts Active Spray Alert${if (activeAlerts > 1) "s" else ""}!",
                                    fontWeight = FontWeight.Bold,
                                    color = AlertRed
                                )
                                Text(
                                    "Close hives to protect your bees",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = AlertRed.copy(alpha = 0.7f)
                                )
                            }
                        }
                    }
                }
            }

            // Bee Health Overview Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp)
                    ) {
                        Text(
                            "Bee Health Dashboard",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            "Protecting pollinators, improving yields",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.Gray
                        )
                    }
                }
            }

            // Stat Cards
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    BeeStatCard(
                        modifier = Modifier.weight(1f),
                        title = "Hive Locations",
                        value = totalHiveLocations.toString(),
                        icon = Icons.Default.Map,
                        color = HoneyGold
                    )
                    BeeStatCard(
                        modifier = Modifier.weight(1f),
                        title = "Colonies",
                        value = totalColonies.toString(),
                        icon = Icons.Default.Home,
                        color = WaxBrown
                    )
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    BeeStatCard(
                        modifier = Modifier.weight(1f),
                        title = "Healthy Hives",
                        value = healthyHives.toString(),
                        icon = Icons.Default.Favorite,
                        color = SuccessGreen
                    )
                    BeeStatCard(
                        modifier = Modifier.weight(1f),
                        title = "Honey (kg)",
                        value = String.format("%.1f", totalHoneyKg),
                        icon = Icons.Default.Star,
                        color = HoneyDark
                    )
                }
            }

            // Quick Actions
            item {
                Text(
                    "Quick Actions",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    BeeActionCard(
                        modifier = Modifier.weight(1f),
                        title = "Hive Map",
                        icon = Icons.Default.Map,
                        onClick = onNavigateToMap
                    )
                    BeeActionCard(
                        modifier = Modifier.weight(1f),
                        title = "Spray Alerts",
                        icon = Icons.Default.NotificationsActive,
                        onClick = onNavigateToAlerts
                    )
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    BeeActionCard(
                        modifier = Modifier.weight(1f),
                        title = "Add Hive",
                        icon = Icons.Default.Add,
                        onClick = onNavigateToAddHive
                    )
                    BeeActionCard(
                        modifier = Modifier.weight(1f),
                        title = "Bee-Friendly Tips",
                        icon = Icons.Default.Eco,
                        onClick = onNavigateToTips
                    )
                }
            }
        }
    }
}

@Composable
fun BeeStatCard(modifier: Modifier = Modifier, title: String, value: String, icon: ImageVector, color: Color) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(color.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    icon,
                    contentDescription = null,
                    tint = color,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                value,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = color
            )
            Text(
                title,
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BeeActionCard(modifier: Modifier = Modifier, title: String, icon: ImageVector, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = HoneyGold.copy(alpha = 0.1f))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                icon,
                contentDescription = title,
                tint = HoneyDark,
                modifier = Modifier.size(32.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                title,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Medium,
                color = HoneyDark
            )
        }
    }
}
