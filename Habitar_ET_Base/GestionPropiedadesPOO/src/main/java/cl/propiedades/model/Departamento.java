package cl.propiedades.model;

// Clase hija: hereda todo de Propiedad
public class Departamento extends Propiedad {

    public Departamento(int id, String direccion, String comuna, int precio) {
        super(id, direccion, comuna, precio);
    }

    @Override
    public String getTipo() {
        return "Departamento";
    }
}
