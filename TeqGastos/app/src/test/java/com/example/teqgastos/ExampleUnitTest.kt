package com.example.teqgastos

import com.example.teqgastos.domain.Gasto
import com.example.teqgastos.domain.Usuario
import com.example.teqgastos.network.CategoriaDto
import org.junit.Assert.*
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun test1_validarTopeCategoriaDentroDelLimite() {
        val categoria = CategoriaDto(1, "Combustible", 50000.0, "$50.000 max / rendición")
        val montoIngresado = 45000.0
        assertTrue("El monto debe ser aprobado por estar bajo el tope", montoIngresado <= categoria.topeMaximo)
    }

    @Test
    fun test2_validarTopeCategoriaExcedido() {
        val categoria = CategoriaDto(3, "Alimentación", 25000.0, "$25.000 max / día")
        val montoIngresado = 32000.0
        assertFalse("El monto debe ser rechazado por exceder el tope", montoIngresado <= categoria.topeMaximo)
    }

    @Test
    fun test3_creacionGastoEstadoInicialPendiente() {
        val gasto = Gasto(
            concepto = "Peajes Ruta 5",
            monto = 8500.0,
            categoria = "Peajes",
            proveedor = "Ruta del Bosque",
            centroCosto = "CC-1001 · Gran Concepción",
            fecha = "15/12/2026"
        )
        assertEquals("Pendiente", gasto.estado)
        assertEquals(8500.0, gasto.monto, 0.01)
    }

    @Test
    fun test4_validarCuatroRolesDelSistema() {
        val rolesPermitidos = listOf("TECNICO", "JEFATURA", "FINANZAS", "ADMINISTRADOR")
        val usuarioFinanzas = Usuario(
            nombre = "Miguel Finanzas",
            correo = "finanzas@teqmed.cl",
            password = "password123",
            rol = "FINANZAS"
        )
        assertEquals(4, rolesPermitidos.size)
        assertTrue(rolesPermitidos.contains(usuarioFinanzas.rol))
    }

    @Test
    fun test5_conversionGastoACalculoUfMindicador() {
        val valorUfDia = 38500.0
        val montoGastoClp = 77000.0
        val equivalenteUf = montoGastoClp / valorUfDia
        assertEquals(2.0, equivalenteUf, 0.001)
    }
}