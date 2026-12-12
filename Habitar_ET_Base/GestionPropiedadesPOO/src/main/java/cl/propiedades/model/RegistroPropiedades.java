package cl.propiedades.model;

import java.util.ArrayList;

// Guarda la lista de propiedades (solo en memoria)
public class RegistroPropiedades {

    private ArrayList<Propiedad> propiedades = new ArrayList<>();
    private int siguienteId = 1;

    public void agregar(String tipo, String direccion, String comuna, int precio) {
        Propiedad nueva;

        if (tipo.equals("Departamento")) {
            nueva = new Departamento(siguienteId, direccion, comuna, precio);
        } else if (tipo.equals("Casa")) {
            nueva = new Casa(siguienteId, direccion, comuna, precio);
        } else {
            nueva = new LocalComercial(siguienteId, direccion, comuna, precio);
        }

        propiedades.add(nueva);
        siguienteId++;
    }

    // R1: una propiedad Arrendada no se puede eliminar
    public boolean eliminar(Propiedad propiedad) {
        if (propiedad.estaArrendada()) {
            return false;
        }
        return propiedades.remove(propiedad);
    }

    // I3: la propiedad debe cumplir el tipo Y la búsqueda
    public ArrayList<Propiedad> filtrar(String tipo, String texto) {
        ArrayList<Propiedad> resultado = new ArrayList<>();
        String buscado = texto.trim().toLowerCase();

        for (Propiedad p : propiedades) {
            boolean cumpleTipo = tipo.equals("Todos") || p.getTipo().equals(tipo);
            boolean cumpleTexto = p.getDireccion().toLowerCase().contains(buscado)
                    || p.getComuna().toLowerCase().contains(buscado);

            if (cumpleTipo && cumpleTexto) {
                resultado.add(p);
            }
        }
        return resultado;
    }
}
