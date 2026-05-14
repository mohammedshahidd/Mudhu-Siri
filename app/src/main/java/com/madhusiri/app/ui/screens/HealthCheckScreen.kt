package com.madhusiri.app.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.madhusiri.app.ui.theme.BeeBlack
import com.madhusiri.app.ui.theme.HoneyGold
import com.madhusiri.app.ui.theme.NatureGreen
import com.madhusiri.app.viewmodel.HealthCheckViewModel

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun HealthCheckScreen(
    hiveId: Int,
    onNavigateBack: () -> Unit,
    healthCheckViewModel: HealthCheckViewModel = viewModel()
) {
    val context = LocalContext.current
    val submitting by healthCheckViewModel.submitting.collectAsState()

    var healthStatus by remember { mutableStateOf("Healthy") }
    var honeyKg by remember { mutableStateOf("") }
    var queenPresent by remember { mutableStateOf(true) }
    var broodPattern by remember { mutableStateOf("Good") }
    var pestIssues by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }

    val healthStatuses = listOf("Healthy", "Weak", "Critical", "Dead")
    val broodPatterns = listOf("Good", "Spotty", "None")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Health Check") },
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                "Log Hive Health",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = HoneyGold
            )

            // Health Status
            Text("Health Status", style = MaterialTheme.typography.labelLarge)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                healthStatuses.forEach { status ->
                    FilterChip(
                        selected = healthStatus == status,
                        onClick = { healthStatus = status },
                        label = { Text(status) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = when (status) {
                                "Healthy" -> NatureGreen.copy(alpha = 0.2f)
                                "Dead", "Critical" -> MaterialTheme.colorScheme.error.copy(alpha = 0.2f)
                                else -> HoneyGold.copy(alpha = 0.2f)
                            }
                        )
                    )
                }
            }

            // Honey Production
            OutlinedTextField(
                value = honeyKg,
                onValueChange = { honeyKg = it.filter { c -> c.isDigit() || c == '.' } },
                label = { Text("Honey Production (kg)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Queen Present
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = queenPresent,
                    onCheckedChange = { queenPresent = it },
                    colors = CheckboxDefaults.colors(checkedColor = NatureGreen)
                )
                Text("Queen Bee Present")
            }

            // Brood Pattern
            Text("Brood Pattern", style = MaterialTheme.typography.labelLarge)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                broodPatterns.forEach { pattern ->
                    FilterChip(
                        selected = broodPattern == pattern,
                        onClick = { broodPattern = pattern },
                        label = { Text(pattern) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = HoneyGold.copy(alpha = 0.15f)
                        )
                    )
                }
            }

            // Pest Issues
            OutlinedTextField(
                value = pestIssues,
                onValueChange = { if (it.length <= 100) pestIssues = it },
                label = { Text("Pest Issues (optional)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Notes
            OutlinedTextField(
                value = notes,
                onValueChange = { if (it.length <= 200) notes = it },
                label = { Text("Notes (optional)") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 2,
                maxLines = 4
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    healthCheckViewModel.submitHealthCheck(
                        hiveId = hiveId,
                        healthStatus = healthStatus,
                        honeyProductionKg = honeyKg.toDoubleOrNull() ?: 0.0,
                        queenPresent = queenPresent,
                        broodPattern = broodPattern,
                        pestIssues = pestIssues.ifBlank { null },
                        notes = notes.ifBlank { null }
                    )
                    Toast.makeText(context, "Health check logged!", Toast.LENGTH_SHORT).show()
                    onNavigateBack()
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = !submitting,
                colors = ButtonDefaults.buttonColors(containerColor = HoneyGold),
                shape = RoundedCornerShape(12.dp)
            ) {
                if (submitting) {
                    CircularProgressIndicator(modifier = Modifier.size(20.dp), color = BeeBlack)
                } else {
                    Text("Save Health Check", color = BeeBlack, modifier = Modifier.padding(vertical = 4.dp))
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
