package com.motosurimbo.presentation.screens.form

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.motosurimbo.presentation.viewmodels.UnitViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormScreen(
    viewModel: UnitViewModel,
    mode: String,
    unitId: Int,
    onSave: () -> Unit,
    onCancel: () -> Unit
) {
    val currentUnit by viewModel.currentUnit.collectAsStateWithLifecycle()
    val isLoading by viewModel.isLoading.collectAsStateWithLifecycle()

    // 1. CARGA DE DATOS INICIAL
    LaunchedEffect(unitId) {
        if (mode == "edit" && unitId > 0) {
            viewModel.loadUnitById(unitId)
        } else {
            viewModel.resetForm()
        }
    }

    // 2. SINCRONIZACIÓN CON EL VIEWMODEL
    LaunchedEffect(currentUnit) {
        if (mode == "edit" && currentUnit != null) {
            viewModel.setFields(currentUnit!!)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (mode == "add") "Nueva Unidad" else "Editar Unidad",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onCancel) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Cancelar")
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            if (mode == "add") {
                                viewModel.createUnit()
                            } else {
                                viewModel.updateUnit(unitId)
                            }
                            onSave()
                        },
                        // Validamos usando las variables del ViewModel
                        enabled = viewModel.unitNumberInput.isNotBlank() &&
                                viewModel.driverNameInput.isNotBlank() &&
                                viewModel.licensePlateInput.isNotBlank()
                    ) {
                        Icon(Icons.Default.Save, contentDescription = "Guardar")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (isLoading) {
                CircularProgressIndicator()
            } else {
                // CAMPO: Número económico
                OutlinedTextField(
                    value = viewModel.unitNumberInput,
                    onValueChange = { viewModel.onUnitNumberChange(it) },
                    label = { Text("Número Económico") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    isError = viewModel.unitNumberInput.isBlank()
                )

                Spacer(modifier = Modifier.height(12.dp))

                // CAMPO: Nombre del conductor
                OutlinedTextField(
                    value = viewModel.driverNameInput,
                    onValueChange = { viewModel.onDriverNameChange(it) },
                    label = { Text("Nombre del Conductor") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    isError = viewModel.driverNameInput.isBlank()
                )

                Spacer(modifier = Modifier.height(12.dp))

                // CAMPO: Placas
                OutlinedTextField(
                    value = viewModel.licensePlateInput,
                    onValueChange = { viewModel.onLicensePlateChange(it) },
                    label = { Text("Placas") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    isError = viewModel.licensePlateInput.isBlank()
                )

                Spacer(modifier = Modifier.height(12.dp))

                // CAMPO: Estado (Selector solo lectura)
                OutlinedTextField(
                    value = viewModel.statusInput,
                    onValueChange = { },
                    readOnly = true,
                    label = { Text("Estado") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Botones de estado (FilterChips)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = viewModel.statusInput == "Activo",
                        onClick = { viewModel.onStatusChange("Activo") },
                        label = { Text("Activo") }
                    )
                    FilterChip(
                        selected = viewModel.statusInput == "Mantenimiento",
                        onClick = { viewModel.onStatusChange("Mantenimiento") },
                        label = { Text("Mantenimiento") }
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text("Turno", fontWeight = FontWeight.Medium)
                Spacer(modifier = Modifier.height(4.dp))

                // Botones de Turno
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = viewModel.shiftInput == "Matutino",
                        onClick = { viewModel.onShiftChange("Matutino") },
                        label = { Text("Matutino") }
                    )
                    FilterChip(
                        selected = viewModel.shiftInput == "Vespertino",
                        onClick = { viewModel.onShiftChange("Vespertino") },
                        label = { Text("Vespertino") }
                    )
                }
            }
        }
    }
}