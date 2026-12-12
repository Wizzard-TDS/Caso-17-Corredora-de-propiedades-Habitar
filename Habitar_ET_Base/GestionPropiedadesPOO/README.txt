GESTIÓN DE PROPIEDADES (JavaFX 17 + Maven)

Ejecutar: abrir como proyecto Maven y correr cl.propiedades.Launcher
          (o en terminal: mvn clean javafx:run). Requiere JDK 17+.

Conceptos de POO usados:
  Interface ........ Gestionable
  Clase abstracta .. Propiedad (implements Gestionable)
  Herencia ......... Departamento, Casa, LocalComercial (extends Propiedad)
  Polimorfismo ..... getTipo()
  Encapsulamiento .. atributos private con getters

R1: Propiedad.avanzarEstado / editar, RegistroPropiedades.eliminar
I3: RegistroPropiedades.filtrar
