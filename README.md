# U4-ejercicio2
# Sistema de Cálculo de Impuestos Salariales

## Objetivo principal del ejercicio

Implementar un sistema en Java que permita calcular impuestos de diferentes perfiles laborales aplicando los conceptos de abstracción, herencia y polimorfismo.

## Descripción

El programa administra tres tipos de trabajadores:

- **EmpleadoRelacionDependencia:** calcula un impuesto del 10% sobre el sueldo bruto.
- **Autonomo:** calcula un impuesto del 15% sobre sus ingresos mensuales.
- **DirectorEmpresa:** calcula un impuesto del 20% sobre sus honorarios.

La clase abstracta `Trabajador` establece los atributos y el método común `calcularImpuesto()`.

La clase `EstudioContable` procesa una colección de trabajadores, calcula sus impuestos individuales y obtiene la recaudación total.

## Conceptos aplicados

- Clases abstractas.
- Herencia.
- Constructores y `super()`.
- Sobrescritura de métodos (`@Override`).
- Polimorfismo.
- Colecciones mediante `ArrayList`.
- Acumulación de importes.

## Resultado

El sistema genera un reporte financiero con los datos de cada trabajador, sus respectivos impuestos y la recaudación total.

**Nota:** Las alícuotas utilizadas son ficticias y se emplean únicamente con fines educativos.

![U4 ejercicio2](U4%20ejercicio2.png)
