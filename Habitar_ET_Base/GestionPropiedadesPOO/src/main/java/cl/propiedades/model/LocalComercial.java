package cl.propiedades.model;

// Clase hija: hereda todo de Propiedad
public class LocalComercial extends Propiedad {

    public LocalComercial(int id, String direccion, String comuna, int precio) {
        super(id, direccion, comuna, precio);
    }

    @Override
    public String getTipo() {
        return "Local comercial";
    }
}
