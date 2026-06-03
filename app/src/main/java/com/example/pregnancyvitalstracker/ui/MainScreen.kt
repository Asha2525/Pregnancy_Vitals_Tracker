package com.example.pregnancyvitalstracker.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pregnancyvitalstracker.viewmodel.VitalsViewModel

@Composable
fun MainScreen(vitalsViewModel: VitalsViewModel = viewModel()) {
    val vitalsList by vitalsViewModel.allVitals.collectAsState()
    var showDialog by remember { mutableStateOf(false) }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showDialog = true },
                containerColor = PurpleDark
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Vitals", tint = Color.White)
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text(
                    "Track My Pregnancy",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = PurpleDark
                )
            }

            if (vitalsList.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "No vitals logged yet.\nTap + to add your first entry.",
                        color = Color.Gray,
                        textAlign = TextAlign.Center
                    )
                }
            } else {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(vitalsList) { vitals ->
                        VitalsCard(vitals = vitals)
                    }
                }
            }
        }

        if (showDialog) {
            AddVitalsDialog(
                onDismiss = { showDialog = false },
                onSubmit = { sys, dia, hr, wt, kicks ->
                    vitalsViewModel.addVitals(sys, dia, hr, wt, kicks)
                }
            )
        }
    }
}