# CoopeTica R.L. - Sistema de gestión

Proyecto Programado del curso BIS04 Programación II, Universidad Latina de Costa Rica, cuatrimestre C3-2026.

## Integrantes

| Nombre | Carné |
|---|---|
| Santiago Gutiérrez Monge | 2006020225 |
| Sofía Cordero | 202401111586 |

## Descripción

Sistema de escritorio para CoopeTica R.L., una cooperativa de ahorro y crédito con varias sucursales. Centraliza el registro de sucursales y asociados, los aportes, las cuentas de ahorro y corrientes, los préstamos con sus cuotas y los reportes, y guarda toda la información en archivos de texto para que se conserve entre sesiones.

## Requisitos

- JDK 25
- Apache NetBeans con soporte para JDK 25
- Git

## Cómo ejecutarlo

1. Clonar el repositorio:
   `git clone https://github.com/SantiagoGM0186/bis04-coopetica-gutierrez-cordero.git`
2. En NetBeans, ir a **File → Open Project** y abrir la carpeta `bis04-coopetica-gutierrez-cordero`.
3. Si NetBeans muestra un aviso para resolver problemas del proyecto, aceptarlo.
4. Compilar con **Clean and Build Project**.
5. Ejecutar con **Run Project**. Se abre la ventana principal de CoopeTica con un botón por módulo.
6. Para correr las pruebas unitarias, usar **Test Project**. Las pruebas usan JUnit 4, que viene incluido en NetBeans.

Al arrancar, el sistema crea la carpeta `datos` con sus archivos de texto si no existen. El formato de cada archivo está documentado en el manual técnico.

## Estado del proyecto

| # | Módulo | Estado |
|---|---|---|
| 1 | Sucursales | Pendiente |
| 2 | Asociados | Pendiente |
| 3 | Aportes | Pendiente |
| 4 | Cuentas | Completo: abrir cuentas de ahorro y corrientes, consultar saldo, depositar y retirar |
| 5 | Préstamos | Completo: solicitud con generación automática de cuotas y dos políticas de interés |
| 6 | Cuotas | Completo: listar cuotas de un préstamo y marcarlas como pagadas |
| 7 | Persistencia | Completo para cuentas, préstamos y cuotas; falta conectar sucursales y asociados |
| 8 | Reportes | Parcial: el reporte de préstamos activos funciona y se guarda con JFileChooser; falta el de asociados por sucursal |

Mientras no existan los módulos de Sucursales y Asociados, Cuentas y Préstamos reciben la cédula del asociado sin verificar que esté registrado.

El diagrama de clases está en `docs/modelo.puml`.
