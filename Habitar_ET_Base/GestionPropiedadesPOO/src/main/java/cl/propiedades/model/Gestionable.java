package cl.propiedades.model;

// Interface: define las acciones que toda propiedad debe tener
public interface Gestionable {

    void avanzarEstado();

    boolean estaArrendada();

    boolean editar(String direccion, String comuna, int precio);
}
