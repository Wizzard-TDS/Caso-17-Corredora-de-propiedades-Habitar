package cl.propiedades.controller;

import cl.propiedades.model.Propiedad;
import cl.propiedades.model.RegistroPropiedades;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.Optional;

public class PropiedadController {

    // Elementos de la pantalla (mismo nombre que el fx:id del FXML)
    @FXML private TextField txtBuscar;
    @FXML private ComboBox<String> cbFiltroTipo;

    @FXML private TableView<Propiedad> tabla;
    @FXML private TableColumn<Propiedad, Integer> colId;
    @FXML private TableColumn<Propiedad, String> colDireccion;
    @FXML private TableColumn<Propiedad, String> colComuna;
    @FXML private TableColumn<Propiedad, String> colTipo;
    @FXML private TableColumn<Propiedad, Integer> colPrecio;
    @FXML private TableColumn<Propiedad, String> colEstado;

    @FXML private TextField txtDireccion;
    @FXML private TextField txtComuna;
    @FXML private ComboBox<String> cbTipo;
    @FXML private TextField txtPrecio;
    @FXML private Label lblEstado;
    @FXML private Label lblMensaje;

    @FXML private Button btnAgregar;
    @FXML private Button btnGuardar;
    @FXML private Button btnAvanzar;
    @FXML private Button btnEliminar;

    private RegistroPropiedades registro = new RegistroPropiedades();
    private ObservableList<Propiedad> listaTabla = FXCollections.observableArrayList();
    private Propiedad seleccionada; // la que se muestra en el formulario

    // Se ejecuta automáticamente al cargar la pantalla
    @FXML
    public void initialize() {
        // Cada columna llama al get correspondiente (ej: "id" usa getId())
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colDireccion.setCellValueFactory(new PropertyValueFactory<>("direccion"));
        colComuna.setCellValueFactory(new PropertyValueFactory<>("comuna"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        tabla.setItems(listaTabla);

        // Datos de ejemplo
        registro.agregar("Departamento", "Av. Providencia 1234", "Providencia", 550000);
        registro.agregar("Casa", "Los Aromos 45", "Maipú", 620000);
        registro.agregar("Local comercial", "San Diego 890", "Santiago", 900000);

        cbTipo.getItems().addAll("Departamento", "Casa", "Local comercial");
        cbFiltroTipo.getItems().addAll("Todos", "Departamento", "Casa", "Local comercial");
        cbFiltroTipo.setValue("Todos");

        actualizarTabla();
        limpiarFormulario();
    }

    // I3: se llama al escribir en el buscador o al cambiar el selector
    @FXML
    public void filtrar() {
        actualizarTabla();

        if (seleccionada != null) {
            if (listaTabla.contains(seleccionada)) {
                tabla.getSelectionModel().select(seleccionada);
            } else {
                limpiarFormulario();
            }
        }
    }

    // Se llama al hacer clic (o usar las flechas) en la tabla
    @FXML
    public void seleccionarFila() {
        Propiedad p = tabla.getSelectionModel().getSelectedItem();
        if (p != null) {
            mostrar(p);
        }
    }

    @FXML
    public void agregar() {
        if (!datosValidos()) {
            return;
        }
        registro.agregar(cbTipo.getValue(), txtDireccion.getText().trim(),
                txtComuna.getText().trim(), Integer.parseInt(txtPrecio.getText().trim()));
        actualizarTabla();
        limpiarFormulario();
        lblMensaje.setText("Propiedad agregada.");
    }

    @FXML
    public void guardar() {
        if (seleccionada == null || !datosValidos()) {
            return;
        }
        boolean editada = seleccionada.editar(txtDireccion.getText().trim(),
                txtComuna.getText().trim(), Integer.parseInt(txtPrecio.getText().trim()));
        if (editada) {
            refrescar("Cambios guardados.");
        }
    }

    // R1
    @FXML
    public void avanzar() {
        if (seleccionada == null) {
            return;
        }
        if (seleccionada.getEstado().equals("Reservada")
                && !confirmar("Si pasa a Arrendada ya no podrá editarla ni eliminarla. ¿Continuar?")) {
            return;
        }
        seleccionada.avanzarEstado();
        refrescar("Estado actualizado a " + seleccionada.getEstado() + ".");
    }

    @FXML
    public void eliminar() {
        if (seleccionada == null || !confirmar("¿Eliminar esta propiedad?")) {
            return;
        }
        if (registro.eliminar(seleccionada)) {
            actualizarTabla();
            limpiarFormulario();
            lblMensaje.setText("Propiedad eliminada.");
        }
    }

    @FXML
    public void limpiarFormulario() {
        seleccionada = null;
        tabla.getSelectionModel().clearSelection();
        txtDireccion.clear();
        txtComuna.clear();
        txtPrecio.clear();
        cbTipo.setValue(null);
        lblEstado.setText("Captada (nueva)");
        lblMensaje.setText("");
        bloquearCampos(false);
        cbTipo.setDisable(false);
        btnAgregar.setDisable(false);
        btnGuardar.setDisable(true);
        btnAvanzar.setDisable(true);
        btnEliminar.setDisable(true);
    }

    // Muestra los datos de la propiedad en el formulario
    private void mostrar(Propiedad p) {
        seleccionada = p;
        txtDireccion.setText(p.getDireccion());
        txtComuna.setText(p.getComuna());
        txtPrecio.setText(String.valueOf(p.getPrecio()));
        cbTipo.setValue(p.getTipo());
        lblEstado.setText(p.getEstado());

        boolean bloqueada = p.estaArrendada();
        bloquearCampos(bloqueada);
        cbTipo.setDisable(true); // el tipo lo define la clase, no se cambia
        btnAgregar.setDisable(true);
        btnGuardar.setDisable(bloqueada);
        btnAvanzar.setDisable(bloqueada);
        btnEliminar.setDisable(bloqueada);

        if (bloqueada) {
            lblMensaje.setText("Propiedad Arrendada: no se puede editar ni eliminar.");
        } else {
            lblMensaje.setText("");
        }
    }

    private void bloquearCampos(boolean bloquear) {
        txtDireccion.setDisable(bloquear);
        txtComuna.setDisable(bloquear);
        txtPrecio.setDisable(bloquear);
    }

    private void actualizarTabla() {
        listaTabla.setAll(registro.filtrar(cbFiltroTipo.getValue(), txtBuscar.getText()));
        tabla.refresh();
    }

    // Actualiza la tabla después de modificar la propiedad seleccionada
    private void refrescar(String mensaje) {
        Propiedad p = seleccionada;
        actualizarTabla();

        if (listaTabla.contains(p)) {
            tabla.getSelectionModel().select(p);
            mostrar(p);
        } else {
            limpiarFormulario();
        }
        lblMensaje.setText(mensaje);
    }

    private boolean datosValidos() {
        if (txtDireccion.getText().trim().isEmpty() || txtComuna.getText().trim().isEmpty()) {
            avisar("La dirección y la comuna son obligatorias.");
            return false;
        }
        if (cbTipo.getValue() == null) {
            avisar("Selecciona el tipo de propiedad.");
            return false;
        }
        try {
            if (Integer.parseInt(txtPrecio.getText().trim()) <= 0) {
                avisar("El arriendo debe ser mayor que 0.");
                return false;
            }
        } catch (NumberFormatException e) {
            avisar("El arriendo debe ser un número sin puntos, por ejemplo 450000.");
            return false;
        }
        return true;
    }

    private void avisar(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.WARNING, mensaje);
        alerta.showAndWait();
    }

    private boolean confirmar(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION, mensaje);
        Optional<ButtonType> respuesta = alerta.showAndWait();
        return respuesta.isPresent() && respuesta.get() == ButtonType.OK;
    }
}
