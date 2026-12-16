package com.example.teqgastos.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.teqgastos.data.AppDatabase
import com.example.teqgastos.domain.Gasto
import com.example.teqgastos.network.CategoriaDto
import com.example.teqgastos.network.CentroCostoDto
import com.example.teqgastos.network.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class GastoViewModel(application: Application) : AndroidViewModel(application) {

    private val gastoDao = AppDatabase.getDatabase(application).gastoDao()
    val gastos = gastoDao.obtenerTodosLosGastos()

    private val _categorias = MutableStateFlow<List<CategoriaDto>>(emptyList())
    val categorias: StateFlow<List<CategoriaDto>> = _categorias.asStateFlow()

    private val _centrosCosto = MutableStateFlow<List<CentroCostoDto>>(emptyList())
    val centrosCosto: StateFlow<List<CentroCostoDto>> = _centrosCosto.asStateFlow()

    private val _valorUf = MutableStateFlow<Double?>(null)
    val valorUf: StateFlow<Double?> = _valorUf.asStateFlow()

    private val _mensajeError = MutableStateFlow<String?>(null)
    val mensajeError: StateFlow<String?> = _mensajeError.asStateFlow()

    init {
        cargarDatosRemotos()
    }

    fun cargarDatosRemotos() {
        viewModelScope.launch {
            try {
                _categorias.value = RetrofitClient.backendApi.obtenerCategorias()
                _centrosCosto.value = RetrofitClient.backendApi.obtenerCentrosCosto()
                val remotos = RetrofitClient.backendApi.obtenerGastos()
                remotos.forEach { gastoDao.insertarGasto(it) }
            } catch (_: Exception) {
            }
            try {
                val indicadores = RetrofitClient.mindicadorApi.obtenerIndicadores()
                _valorUf.value = indicadores.uf?.valor
            } catch (_: Exception) {
                _valorUf.value = null
            }
        }
    }

    fun limpiarError() {
        _mensajeError.value = null
    }

    fun validarTopeCategoria(categoria: String, monto: Double): Boolean {
        val topeDinamico = _categorias.value.find { it.nombre == categoria }?.topeMaximo
        val limite = topeDinamico ?: when (categoria) {
            "Alimentación" -> 25000.0
            "Combustible" -> 50000.0
            "Peajes" -> 15000.0
            "Alojamiento" -> 80000.0
            else -> 100000.0
        }
        return monto <= limite
    }

    fun registrarGasto(
        concepto: String,
        montoStr: String,
        categoria: String,
        proveedor: String,
        centroCosto: String,
        fotoUri: String?,
        ubicacion: String?,
        usuarioNombre: String = "Técnico Registrado",
        onSuccess: () -> Unit
    ) {
        val monto = montoStr.toDoubleOrNull()

        if (monto == null || monto <= 0) {
            _mensajeError.value = "Ingresa un monto válido mayor a 0."
            return
        }
        if (proveedor.isBlank()) {
            _mensajeError.value = "Ingresa el nombre del proveedor."
            return
        }
        if (!validarTopeCategoria(categoria, monto)) {
            _mensajeError.value = "El monto excede el límite permitido para $categoria."
            return
        }

        val fechaActual = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())

        val nuevoGasto = Gasto(
            concepto = "$categoria $proveedor",
            monto = monto,
            categoria = categoria,
            proveedor = proveedor,
            centroCosto = centroCosto,
            fecha = fechaActual,
            fotoUri = fotoUri,
            ubicacion = ubicacion,
            estado = "Pendiente",
            usuario = usuarioNombre
        )

        viewModelScope.launch {
            try {
                val guardadoRemoto = RetrofitClient.backendApi.crearGasto(nuevoGasto)
                gastoDao.insertarGasto(guardadoRemoto)
            } catch (_: Exception) {
                gastoDao.insertarGasto(nuevoGasto)
            }
            _mensajeError.value = null
            onSuccess()
        }
    }

    fun actualizarEstadoGasto(gasto: Gasto, nuevoEstado: String) {
        viewModelScope.launch {
            val gastoActualizado = gasto.copy(estado = nuevoEstado)
            try {
                if (gasto.id > 0) {
                    RetrofitClient.backendApi.actualizarEstado(gasto.id, mapOf("estado" to nuevoEstado))
                }
            } catch (_: Exception) {
            }
            gastoDao.insertarGasto(gastoActualizado)
        }
    }

    class Factory(private val application: Application) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(GastoViewModel::class.java)) {
                return GastoViewModel(application) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}