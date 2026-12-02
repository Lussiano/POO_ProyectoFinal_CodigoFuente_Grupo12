# Sistema Integral de Gestión de Proyectos Inmobiliarios y Avance de Obra (POO - 2026-2)

Proyecto final del curso **Programación Orientada a Objetos** (Universidad de Lima - 2026-2), desarrollado en **Java Swing (Apache NetBeans)** sin bases de datos ni librerías externas, utilizando exclusivamente **arreglos estáticos de objetos (`[]`)**, **clases abstractas**, **herencia**, **polimorfismo** e **interfaces**.

## Estructura del Proyecto
- `src/modelo/`: Clases de dominio, interfaces (`Calculable`, `ComprobanteEmitible`), jerarquías abstractas (`Empleado`, `UnidadInmobiliaria`, `Cliente`) y entidades (`Proyecto`, `TorreObra`, `Adicional`, `PaquetePromocional`, `Venta`, `CuotaPago`, `Comprobante`).
- `src/gestion/`: Controlador principal en memoria (`SistemaConstructora`) con arreglos de objetos y validaciones de negocio.
- `src/vista/`: Interfaz gráfica Swing (`FrmLogin`, `FrmPrincipal`) con control de acceso por roles y mapa visual por torre y piso.

## Credenciales de Prueba Precargadas
| Rol | Usuario | Contraseña |
| :--- | :--- | :--- |
| **Administrador** | `admin` | `123` |
| **Asesor Inmobiliario** | `asesor` | `123` |
| **Ingeniero Residente** | `ing` | `123` |

## Cómo ejecutar en NetBeans
1. Abrir Apache NetBeans IDE.
2. Ir a **File > Open Project...** y seleccionar la carpeta `ConstructoraCondominiosPOO`.
3. Ejecutar el proyecto (`F6`); la clase principal es `vista.FrmLogin`.
