package com.madhusiri.app.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState
import com.madhusiri.app.ui.theme.BeeBlack
import com.madhusiri.app.ui.theme.HoneyGold
import com.madhusiri.app.viewmodel.HiveViewModel
import com.madhusiri.app.viewmodel.SprayAlertViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HiveMapScreen(
    onNavigateBack: () -> Unit,
    onNavigateToHiveDetail: (Int) -> Unit,
    hiveViewModel: HiveViewModel = viewModel(),
    sprayAlertViewModel: SprayAlertViewModel = viewModel()
) {
    val hives by hiveViewModel.allHives.collectAsState(initial = emptyList())
    val activeAlerts by sprayAlertViewModel.activeAlerts.collectAsState(initial = emptyList())

    // Default to Karnataka, India
    val defaultPosition = LatLng(13.0827, 77.5877)
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(
            if (hives.isNotEmpty()) LatLng(hives[0].latitude, hives[0].longitude)
            else defaultPosition,
            12f
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Hive Map") },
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
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            GoogleMap(
                modifier = Modifier.fillMaxSize(),
                cameraPositionState = cameraPositionState
            ) {
                // Hive markers (yellow/gold)
                hives.forEach { hive ->
                    Marker(
                        state = MarkerState(position = LatLng(hive.latitude, hive.longitude)),
                        title = hive.hiveLabel,
                        snippet = "${hive.ownerName} - ${hive.hiveCount} colonies",
                        icon = BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_YELLOW),
                        onInfoWindowClick = { onNavigateToHiveDetail(hive.id) }
                    )
                }

                // Spray alert markers (red)
                activeAlerts.forEach { alert ->
                    Marker(
                        state = MarkerState(position = LatLng(alert.latitude, alert.longitude)),
                        title = "Spray Alert!",
                        snippet = "${alert.farmerName} - ${alert.pesticideName ?: "Pesticide"}",
                        icon = BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED)
                    )
                }
            }
        }
    }
}
