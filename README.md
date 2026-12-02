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
| 1 | Sucursales | Completo: registrar y listar sucursales |
| 2 | Asociados | Completo: registrar asociados en una sucursal, buscar por cédula y listar |
| 3 | Aportes | Completo: depositar y retirar aportes, consultar saldo de aportes |
| 4 | Cuentas | Completo: abrir cuentas de ahorro y corrientes, consultar saldo, depositar y retirar |
| 5 | Préstamos | Completo: solicitud con generación automática de cuotas y dos políticas de interés |
| 6 | Cuotas | Completo: listar cuotas de un préstamo y marcarlas como pagadas |
| 7 | Persistencia | Completo: sucursales, asociados, cuentas, préstamos y cuotas |
| 8 | Reportes | Completo: préstamos activos y asociados por sucursal, ambos se guardan con JFileChooser |

El diagrama de clases está en `docs/modelo.puml`.
