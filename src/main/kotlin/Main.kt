
data class Empleado(
    val nombre: String,
    val edad: Int,
    val salario: Double,
    val departamento: String
)

fun main() {

    val empleados = listOf(
        Empleado("Ana", 28, 2500.0, "Ventas"),
        Empleado("Luis", 34, 3200.0, "Gobierno"),
        Empleado("María", 40, 4000.0, "Recursos Humanos"),
        Empleado("Pedro", 31, 2800.0, "Ventas"),
        Empleado("Lucía", 29, 2700.0, "estacion de policia"),
        Empleado("Carlos", 36, 3500.0, "estacion de bomberos")
    )


    val mayoresDe30 = empleados.filter { it.edad > 30 }
    println("Empleados mayores de 30 años:")
    mayoresDe30.forEach { println(it) }


    val agrupadosPorDepto = mayoresDe30.groupBy { it.departamento }
    println("\nEmpleados agrupados por departamento:")
    println(agrupadosPorDepto)


    val salarioPromedioPorDepto = agrupadosPorDepto.mapValues { entry ->
        val salarios = entry.value.map { it.salario }
        salarios.average()
    }
    println("\nSalario promedio por departamento:")
    println(salarioPromedioPorDepto)


    val mapaNombreSalario = empleados.associateBy(
        keySelector = { it.nombre },
        valueTransform = { it.salario }
    )
    println("\nMapa nombre → salario:")
    println(mapaNombreSalario)
}
