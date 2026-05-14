package com.madhusiri.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.madhusiri.app.data.database.HiveEntity
import com.madhusiri.app.ui.theme.BeeBlack
import com.madhusiri.app.ui.theme.HoneyDark
import com.madhusiri.app.ui.theme.HoneyGold
import com.madhusiri.app.ui.theme.NatureGreen
import com.madhusiri.app.ui.theme.SurfaceWhite
import com.madhusiri.app.viewmodel.HealthCheckViewModel
import com.madhusiri.app.viewmodel.HiveViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HiveDetailScreen(
    hiveId: Int,
    onNavigateBack: () -> Unit,
    onNavigateToHealthCheck: (Int) -> Unit,
    hiveViewModel: HiveViewModel = viewModel(),
    healthCheckViewModel: HealthCheckViewModel = viewModel()
) {
    val hive by hiveViewModel.getHiveById(hiveId).collectAsState(initial = null)
    val healthChecks by healthCheckViewModel.getHealthChecksForHive(hiveId).collectAsState(initial = emptyList())
    val latestCheck by healthCheckViewModel.getLatestHealthCheck(hiveId).collectAsState(initial = null)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(hive?.hiveLabel ?: "Hive Details") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = BeeBlack)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = HoneyGold,
                    titleContentColor = BeeBlack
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
            // Hive Info Card
            item {
                hive?.let { h ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Column(modifier = Modifier.padding(20.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    Icons.Default.Home,
                                    null,
                                    tint = HoneyGold,
                                    modifier = Modifier.size(32.dp)
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text(
                                        h.hiveLabel,
                                        style = MaterialTheme.typography.titleLarge,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        "Owner: ${h.ownerName}",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = Color.Gray
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.LocationOn, null, tint = HoneyDark, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    "${String.format("%.4f", h.latitude)}, ${String.format("%.4f", h.longitude)}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.Gray
                                )
                            }

                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                "Colonies: ${h.hiveCount}",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Medium
                            )

                            if (!h.notes.isNullOrBlank()) {
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(h.notes, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
                            }
                        }
                    }
                }
            }

            // Latest Health Status
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = when (latestCheck?.healthStatus) {
                            "Healthy" -> NatureGreen.copy(alpha = 0.1f)
                            "Critical", "Dead" -> Color.Red.copy(alpha = 0.1f)
                            else -> HoneyGold.copy(alpha = 0.1f)
                        }
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Default.Favorite,
                                null,
                                tint = when (latestCheck?.healthStatus) {
                                    "Healthy" -> NatureGreen
                                    "Critical", "Dead" -> Color.Red
                                    else -> HoneyDark
                                },
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(
                                    "Health: ${latestCheck?.healthStatus ?: "No check yet"}",
                                    fontWeight = FontWeight.Bold
                                )
                                if (latestCheck != null) {
                                    Text(
                                        "Honey: ${latestCheck!!.honeyProductionKg} kg | Queen: ${if (latestCheck!!.queenPresent) "Yes" else "No"}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color.Gray
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Health Check Button
            item {
                Card(
                    onClick = { onNavigateToHealthCheck(hiveId) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = HoneyGold.copy(alpha = 0.15f))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Log Health Check", fontWeight = FontWeight.Bold, color = HoneyDark)
                        Icon(Icons.Default.ChevronRight, null, tint = HoneyDark)
                    }
                }
            }

            // Health Check History
            if (healthChecks.isNotEmpty()) {
                item {
                    Text(
                        "Health Check History",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }

                items(healthChecks, key = { it.id }) { check ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp),
                        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(check.healthStatus, fontWeight = FontWeight.Bold)
                                Text(
                                    java.text.SimpleDateFormat("dd MMM yyyy", java.util.Locale.getDefault())
                                        .format(java.util.Date(check.checkDate)),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.Gray
                                )
                            }
                            Text(
                                "Honey: ${check.honeyProductionKg} kg | Queen: ${if (check.queenPresent) "Present" else "Absent"}",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.Gray
                            )
                            if (!check.notes.isNullOrBlank()) {
                                Text(check.notes, style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }
            }

            // Delete
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    IconButton(onClick = {
                        hive?.let {
                            hiveViewModel.deleteHive(it)
                            onNavigateBack()
                        }
                    }) {
                        Icon(Icons.Default.Delete, "Delete Hive", tint = Color.Gray)
                    }
                }
            }
        }
    }
}
