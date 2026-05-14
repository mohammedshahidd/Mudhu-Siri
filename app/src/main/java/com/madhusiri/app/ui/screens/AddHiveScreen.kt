package com.madhusiri.app.ui.screens

import android.Manifest
import android.annotation.SuppressLint
import android.content.pm.PackageManager
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import com.google.android.gms.location.LocationServices
import com.madhusiri.app.ui.theme.BeeBlack
import com.madhusiri.app.ui.theme.HoneyGold
import com.madhusiri.app.viewmodel.HiveViewModel

@SuppressLint("MissingPermission")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddHiveScreen(
    onNavigateBack: () -> Unit,
    hiveViewModel: HiveViewModel = viewModel()
) {
    val context = LocalContext.current
    val saving by hiveViewModel.saving.collectAsState()

    var ownerName by remember { mutableStateOf("") }
    var hiveLabel by remember { mutableStateOf("") }
    var latitude by remember { mutableStateOf("") }
    var longitude by remember { mutableStateOf("") }
    var hiveCount by remember { mutableStateOf("1") }
    var notes by remember { mutableStateOf("") }

    val fusedLocationClient = remember { LocationServices.getFusedLocationProviderClient(context) }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        if (permissions.values.any { it }) {
            fusedLocationClient.lastLocation.addOnSuccessListener { location ->
                if (location != null) {
                    latitude = String.format("%.6f", location.latitude)
                    longitude = String.format("%.6f", location.longitude)
                }
            }
        }
    }

    fun getLocation() {
        if (ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION)
            == PackageManager.PERMISSION_GRANTED
        ) {
            fusedLocationClient.lastLocation.addOnSuccessListener { location ->
                if (location != null) {
                    latitude = String.format("%.6f", location.latitude)
                    longitude = String.format("%.6f", location.longitude)
                }
            }
        } else {
            permissionLauncher.launch(
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Pin New Hive") },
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
                "Register Your Hive Location",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = HoneyGold
            )

            OutlinedTextField(
                value = ownerName,
                onValueChange = { if (it.length <= 50) ownerName = it },
                label = { Text("Beekeeper Name") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = hiveLabel,
                onValueChange = { if (it.length <= 30) hiveLabel = it },
                label = { Text("Hive Label (e.g., Farm Hive A)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = hiveCount,
                onValueChange = { hiveCount = it.filter { c -> c.isDigit() } },
                label = { Text("Number of Colonies") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // GPS Location
            OutlinedButton(
                onClick = { getLocation() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.MyLocation, null, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.size(8.dp))
                Text("Tag Current GPS Location")
            }

            if (latitude.isNotBlank() && longitude.isNotBlank()) {
                Text(
                    "Location: $latitude, $longitude",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            OutlinedTextField(
                value = notes,
                onValueChange = { if (it.length <= 150) notes = it },
                label = { Text("Notes (optional)") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 2,
                maxLines = 4
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    if (ownerName.isBlank() || hiveLabel.isBlank()) {
                        Toast.makeText(context, "Please fill owner name and hive label", Toast.LENGTH_SHORT).show()
                        return@Button
                    }
                    if (latitude.isBlank() || longitude.isBlank()) {
                        Toast.makeText(context, "Please tag GPS location", Toast.LENGTH_SHORT).show()
                        return@Button
                    }
                    hiveViewModel.addHive(
                        ownerName = ownerName,
                        hiveLabel = hiveLabel,
                        latitude = latitude.toDoubleOrNull() ?: 0.0,
                        longitude = longitude.toDoubleOrNull() ?: 0.0,
                        hiveCount = hiveCount.toIntOrNull() ?: 1,
                        notes = notes.ifBlank { null }
                    )
                    Toast.makeText(context, "Hive pinned!", Toast.LENGTH_SHORT).show()
                    onNavigateBack()
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = !saving,
                colors = ButtonDefaults.buttonColors(containerColor = HoneyGold),
                shape = RoundedCornerShape(12.dp)
            ) {
                if (saving) {
                    CircularProgressIndicator(modifier = Modifier.size(20.dp), color = BeeBlack)
                } else {
                    Text("Pin Hive Location", color = BeeBlack, modifier = Modifier.padding(vertical = 4.dp))
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
