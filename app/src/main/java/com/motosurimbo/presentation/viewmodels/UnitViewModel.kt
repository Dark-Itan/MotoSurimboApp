package com.motosurimbo.presentation.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.motosurimbo.domain.entities.MotoUnit
import com.motosurimbo.domain.usecases.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class UnitViewModel(
    private val getUnitsUseCase: GetUnitsUseCase,
    private val getUnitByIdUseCase: GetUnitByIdUseCase,
    private val createUnitUseCase: CreateUnitUseCase,
    private val updateUnitUseCase: UpdateUnitUseCase,
    private val deleteUnitUseCase: DeleteUnitUseCase
) : ViewModel() {

    // Uso de StateFlow
    private val _units = MutableStateFlow<List<MotoUnit>>(emptyList())
    val units = _units.asStateFlow()

    private val _currentUnit = MutableStateFlow<MotoUnit?>(null)
    val currentUnit = _currentUnit.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    // --- ESTADOS DEL FORMULARIO (Sustituyen a los 'remember' de la pantalla) ---
    // Usamos mutableStateOf para que Compose detecte cambios directamente
    var unitNumberInput by mutableStateOf("")
        private set
    var driverNameInput by mutableStateOf("")
        private set
    var licensePlateInput by mutableStateOf("")
        private set
    var statusInput by mutableStateOf("Activo")
        private set
    var shiftInput by mutableStateOf("Matutino")
        private set

    // Funciones para actualizar los estados desde la UI
    fun onUnitNumberChange(newValue: String) { unitNumberInput = newValue }
    fun onDriverNameChange(newValue: String) { driverNameInput = newValue }
    fun onLicensePlateChange(newValue: String) { licensePlateInput = newValue }
    fun onStatusChange(newValue: String) { statusInput = newValue }
    fun onShiftChange(newValue: String) { shiftInput = newValue }

    // Carga los datos de una unidad en los campos de texto (para editar)
    fun setFields(unit: MotoUnit) {
        unitNumberInput = unit.unitNumber
        driverNameInput = unit.driverName
        licensePlateInput = unit.licensePlate
        statusInput = unit.status
        shiftInput = unit.shift
    }

    // Limpia el formulario (para agregar nueva unidad)
    fun resetForm() {
        unitNumberInput = ""
        driverNameInput = ""
        licensePlateInput = ""
        statusInput = "Activo"
        shiftInput = "Matutino"
    }

    // --- LÓGICA DE NEGOCIO (CASOS DE USO) ---

    fun loadUnits() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _units.value = getUnitsUseCase()
                _error.value = null
            } catch (e: Exception) {
                _error.value = "Error al cargar: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun loadUnitById(id: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val unit = getUnitByIdUseCase(id)
                _currentUnit.value = unit
                _error.value = null
            } catch (e: Exception) {
                _error.value = "Error al cargar unidad"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun createUnit() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val newUnit = createUnitUseCase(
                    unitNumberInput, driverNameInput, licensePlateInput, statusInput, shiftInput
                )
                _units.value = _units.value + newUnit
                _error.value = null
            } catch (e: Exception) {
                _error.value = "Error al crear"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun updateUnit(id: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val updated = updateUnitUseCase(
                    id, unitNumberInput, driverNameInput, licensePlateInput, statusInput, shiftInput
                )
                if (updated != null) {
                    _units.value = _units.value.map { if (it.id == id) updated else it }
                    if (_currentUnit.value?.id == id) _currentUnit.value = updated
                }
                _error.value = null
            } catch (e: Exception) {
                _error.value = "Error al actualizar"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun deleteUnit(id: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val deleted = deleteUnitUseCase(id)
                if (deleted) {
                    _units.value = _units.value.filter { it.id != id }
                    if (_currentUnit.value?.id == id) _currentUnit.value = null
                }
                _error.value = null
            } catch (e: Exception) {
                _error.value = "Error al eliminar"
            } finally {
                _isLoading.value = false
            }
        }
    }
}