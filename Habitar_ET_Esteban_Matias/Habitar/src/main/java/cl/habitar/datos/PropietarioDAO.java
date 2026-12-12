package cl.habitar.datos;

import cl.habitar.modelo.DatoInvalidoException;
import cl.habitar.modelo.Propietario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PropietarioDAO {

    public ArrayList<Propietario> listar() throws SQLException, DatoInvalidoException {
        ArrayList<Propietario> lista = new ArrayList<>();
        String sql = "SELECT rut, nombre, correo FROM propietario ORDER BY nombre";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Propietario(rs.getString("rut"), rs.getString("nombre"),
                        rs.getString("correo")));
            }
        }
        return lista;
    }

    public void insertar(Propietario p) throws SQLException {
        String sql = "INSERT INTO propietario (rut, nombre, correo) VALUES (?, ?, ?)";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getRut());
            ps.setString(2, p.getNombre());
            ps.setString(3, p.getCorreo());
            ps.executeUpdate();
        }
    }
}
