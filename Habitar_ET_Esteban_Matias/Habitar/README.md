# Corredora Habitar (Caso 17) - Variante R1 e I3

## Cómo ejecutar
1. Crear las tablas con `sql/habitar_mysql.sql` o `sql/habitar_oracle.sql`.
2. Poner URL, usuario y clave en `datos/Conexion.java`.
3. Abrir como proyecto Maven (JDK 17+) y ejecutar `cl.habitar.Launcher`
   (o `mvn clean javafx:run`).

## Dónde está cada requisito
| Requisito | Dónde |
|---|---|
| C1 herencia y clase abstracta | Propiedad, Departamento, Casa, LocalComercial |
| C2 polimorfismo | getComision() |
| C3 interfaz | ConGastosComunes |
| C4 uno a muchos | Propietario, clave foránea rut_propietario |
| C5 identificador | constructor de Propiedad, PropiedadDAO.existe() |
| C6 estados | Propiedad |
| C7 excepciones | DatoInvalidoException |
| RF1, RF4, RF6 | formulario.fxml, FormularioController |
| RF2, RF3, RF5 | principal.fxml, PrincipalController |
| RF7 | estilos.css |
| RF8 base de datos | paquete datos |
| R1 | avanzarEstado(), obtenerModificable(), SQL de PropiedadDAO |
| I3 | PrincipalController.filtrar() |

## Supuesto
El caso no indica cuánto es el gasto común: se usó $1.200/m2 en departamentos
y $1.800/m2 en locales.
