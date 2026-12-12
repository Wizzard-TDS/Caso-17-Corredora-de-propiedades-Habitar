package cl.propiedades.model;

// Clase padre abstracta: no se puede crear una "Propiedad" sin un tipo
public abstract class Propiedad implements Gestionable {

    private int id;
    private String direccion;
    private String comuna;
    private int precio;
    private String estado;

    public Propiedad(int id, String direccion, String comuna, int precio) {
        this.id = id;
        this.direccion = direccion;
        this.comuna = comuna;
        this.precio = precio;
        this.estado = "Captada"; // toda propiedad parte como Captada
    }

    // Cada clase hija dice de qué tipo es (polimorfismo)
    public abstract String getTipo();

    // R1: solo se puede pasar al estado siguiente.
    // No existe setEstado(), así nadie puede saltarse un paso.
    @Override
    public void avanzarEstado() {
        if (estado.equals("Captada")) {
            estado = "Publicada";
        } else if (estado.equals("Publicada")) {
            estado = "Reservada";
        } else if (estado.equals("Reservada")) {
            estado = "Arrendada";
        }
    }

    @Override
    public boolean estaArrendada() {
        return estado.equals("Arrendada");
    }

    // R1: una propiedad Arrendada no se puede editar
    @Override
    public boolean editar(String direccion, String comuna, int precio) {
        if (estaArrendada()) {
            return false;
        }
        this.direccion = direccion;
        this.comuna = comuna;
        this.precio = precio;
        return true;
    }

    public int getId() {
        return id;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getComuna() {
        return comuna;
    }

    public int getPrecio() {
        return precio;
    }

    public String getEstado() {
        return estado;
    }
}
