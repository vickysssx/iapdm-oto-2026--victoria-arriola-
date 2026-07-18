package com.iapdm.registroempleados.model

/**
 * Representa a un empleado registrado en la aplicación.
 */
data class Empleado(
    val id: Int,
    val nombreCompleto: String,
    val cargo: String,
    val departamento: String,
    val salario: String,
    val fechaContratacion: String
)
