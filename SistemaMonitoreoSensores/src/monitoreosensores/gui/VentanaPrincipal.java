/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package monitoreosensores.gui;

import javax.swing.*;
import monitoreosensores.modelo.*;
import monitoreosensores.persistencia.ArchivoDatos;
import monitoreosensores.servicio.SistemaSensores;
/**
 *
 * @author User
 */
public class VentanaPrincipal extends JFrame{
    
    private SistemaSensores sistema;
    private ArchivoDatos archivoDatos;

    private JTextField txtCodigo;
    private JTextField txtNombre;
    private JTextField txtUnidad;
    private JTextField txtMinimo;
    private JTextField txtMaximo;
    private JTextField txtValorMedicion;
    private JTextField txtCantidadAleatoria;
    
    private JComboBox<String> cmbTipoSensor;
    private JComboBox<Sensor> cmbSensores;

    private JTextArea areaResultados;
    
    public VentanaPrincipal(){
        sistema = new SistemaSensores();
        archivoDatos = new ArchivoDatos("datos/sensores.dat");

        setTitle("Sistema de Monitoreo de Sensores");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        inicializarComponentes();
        actualizarUnidadTipo();
    }
    
    private void inicializarComponentes(){

        JLabel lblTitulo = new JLabel("Sistema de Monitoreo y Analisis de Sensores");
        lblTitulo.setBounds(230, 10, 400, 30);
        add(lblTitulo);

        JLabel lblTipo = new JLabel("Tipo:");
        lblTipo.setBounds(30, 60, 100, 25);
        add(lblTipo);

        cmbTipoSensor = new JComboBox<>();
        cmbTipoSensor.addItem("Seleccione tipo");
        cmbTipoSensor.addItem("Temperatura");
        cmbTipoSensor.addItem("Humedad");
        cmbTipoSensor.addItem("Voltaje");
        cmbTipoSensor.addItem("Corriente");
        cmbTipoSensor.addItem("Personalizado");
        cmbTipoSensor.setBounds(120, 60, 160, 25);
        add(cmbTipoSensor);

        JLabel lblCodigo = new JLabel("Codigo:");
        lblCodigo.setBounds(30, 95, 100, 25);
        add(lblCodigo);

        txtCodigo = new JTextField();
        txtCodigo.setBounds(120, 95, 160, 25);
        add(txtCodigo);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(30, 130, 100, 25);
        add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(120, 130, 160, 25);
        add(txtNombre);

        JLabel lblUnidad = new JLabel("Unidad:");
        lblUnidad.setBounds(30, 165, 100, 25);
        add(lblUnidad);

        txtUnidad = new JTextField();
        txtUnidad.setBounds(120, 165, 160, 25);
        add(txtUnidad);

        JLabel lblMinimo = new JLabel("Minimo:");
        lblMinimo.setBounds(30, 200, 100, 25);
        add(lblMinimo);

        txtMinimo = new JTextField();
        txtMinimo.setBounds(120, 200, 160, 25);
        add(txtMinimo);

        JLabel lblMaximo = new JLabel("Maximo:");
        lblMaximo.setBounds(30, 235, 100, 25);
        add(lblMaximo);

        txtMaximo = new JTextField();
        txtMaximo.setBounds(120, 235, 160, 25);
        add(txtMaximo);

        JButton btnAgregarSensor = new JButton("Agregar sensor");
        btnAgregarSensor.setBounds(30, 305, 160, 30);
        add(btnAgregarSensor);

        JLabel lblSensorMedicion = new JLabel("Sensor:");
        lblSensorMedicion.setBounds(350, 60, 100, 25);
        add(lblSensorMedicion);

        cmbSensores = new JComboBox<>();
        cmbSensores.setBounds(430, 60, 250, 25);
        add(cmbSensores);

        JLabel lblValor = new JLabel("Valor:");
        lblValor.setBounds(350, 100, 100, 25);
        add(lblValor);

        txtValorMedicion = new JTextField();
        txtValorMedicion.setBounds(430, 100, 120, 25);
        add(txtValorMedicion);

        JButton btnRegistrarMedicion = new JButton("Registrar medicion");
        btnRegistrarMedicion.setBounds(560, 95, 180, 30);
        add(btnRegistrarMedicion);

        JButton btnEstadisticas = new JButton("Mostrar estadisticas");
        btnEstadisticas.setBounds(430, 195, 220, 30);
        add(btnEstadisticas);

        JLabel lblCantidadAleatoria = new JLabel("Cantidad:");
        lblCantidadAleatoria.setBounds(350, 145, 100, 25);
        add(lblCantidadAleatoria);

        txtCantidadAleatoria = new JTextField();
        txtCantidadAleatoria.setBounds(430, 145, 120, 25);
        add(txtCantidadAleatoria);

        JButton btnAleatorias = new JButton("Generar aleatorias");
        btnAleatorias.setBounds(560, 140, 180, 30);
        add(btnAleatorias);

        btnAleatorias.addActionListener(e -> generarMedicionesAleatorias());
        
        JButton btnVerMediciones = new JButton("Ver mediciones");
        btnVerMediciones.setBounds(430, 235, 220, 30);
        add(btnVerMediciones);

        JButton btnVerAlertas = new JButton("Ver alertas");
        btnVerAlertas.setBounds(430, 275, 220, 30);
        add(btnVerAlertas);
  
        JButton btnEliminarSensor = new JButton("Eliminar sensor");
        btnEliminarSensor.setBounds(200, 305, 160, 30);
        add(btnEliminarSensor);

        JButton btnLimpiar = new JButton("Limpiar campos");
        btnLimpiar.setBounds(30, 345, 160, 30);
        add(btnLimpiar);               
        
        JButton btnVerSensores = new JButton("Ver sensores");
        btnVerSensores.setBounds(200, 345, 160, 30);
        add(btnVerSensores);
        
        JButton btnGuardar = new JButton("Guardar datos");
        btnGuardar.setBounds(430, 325, 220, 30);
        add(btnGuardar);

        JButton btnCargar = new JButton("Cargar datos");
        btnCargar.setBounds(430, 365, 220, 30);
        add(btnCargar);

        JLabel lblResultados = new JLabel("Resultados y registros:");
        lblResultados.setBounds(30, 385, 200, 20);
        add(lblResultados);
        
        areaResultados = new JTextArea();
        areaResultados.setEditable(false);

        JScrollPane scroll = new JScrollPane(areaResultados);
        scroll.setBounds(30, 410, 720, 140);
        add(scroll);

        btnAgregarSensor.addActionListener(e -> agregarSensor());
        btnRegistrarMedicion.addActionListener(e -> registrarMedicion());
        btnEstadisticas.addActionListener(e -> mostrarEstadisticas());
        btnGuardar.addActionListener(e -> guardarDatos());
        btnCargar.addActionListener(e -> cargarDatos());
        btnVerMediciones.addActionListener(e -> verMediciones());
        btnVerAlertas.addActionListener(e -> verAlertas());
        btnEliminarSensor.addActionListener(e -> eliminarSensor());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnVerSensores.addActionListener(e -> verSensores());
        cmbTipoSensor.addActionListener(e -> actualizarUnidadTipo());
    }

    private void agregarSensor(){
        try {
            String tipo = cmbTipoSensor.getSelectedItem().toString();
            
            if (tipo.equals("Seleccione tipo")) {
                areaResultados.setText("Debe seleccionar un tipo de sensor.");
                return;
            }
            
            String codigo = txtCodigo.getText();
            String nombre = txtNombre.getText();
            String unidad = txtUnidad.getText();
            
            double minimo = Double.parseDouble(txtMinimo.getText());
            double maximo = Double.parseDouble(txtMaximo.getText());

            if (codigo.isEmpty() || nombre.isEmpty()) {
                areaResultados.setText("Error: código y nombre son obligatorios.");
                return;
            }

            if (minimo >= maximo) {
                areaResultados.setText("Error: el valor mínimo debe ser menor que el valor máximo.");
                return;
            }

            if (sistema.buscarSensorCodigo(codigo) != null) {
                areaResultados.setText("Error: ya existe un sensor con ese código.");
                return;
            }
            
            Sensor sensor;

            switch (tipo){
                case "Temperatura":
                    sensor = new SensorTemperatura(codigo, nombre, minimo, maximo);
                    break;
                case "Humedad":
                    sensor = new SensorHumedad(codigo, nombre, minimo, maximo);
                    break;
                case "Voltaje":
                    sensor = new SensorVoltaje(codigo, nombre, minimo, maximo);
                    break;
                case "Corriente":
                    sensor = new SensorCorriente(codigo, nombre, minimo, maximo);
                    break;
                default:
                    sensor = new SensorPersonalizado(codigo, nombre, nombre, unidad, minimo, maximo);
                    break;
            }

            sistema.agregarSensor(sensor);
            actualizarComboSensores();

            areaResultados.setText("Sensor agregado correctamente:\n" + sensor);
            
            txtCodigo.setText("");
            txtNombre.setText("");
            txtMinimo.setText("");
            txtMaximo.setText("");
            actualizarUnidadTipo();

        } catch (NumberFormatException e) {
            areaResultados.setText("Error: minimo y maximo deben ser valores numericos.");
        }
    }

    private void registrarMedicion() {
        try {
            Sensor sensor = (Sensor) cmbSensores.getSelectedItem();

            if (sensor == null) {
                areaResultados.setText("Debe seleccionar un sensor.");
                return;
            }

            double valor = Double.parseDouble(txtValorMedicion.getText());

            Alerta alerta = sistema.registrarMedicion(sensor.getCodigo(), valor);

            if (alerta != null) {
                areaResultados.setText("Medicion registrada.\n" + alerta);
            } else {
                areaResultados.setText("Medicion registrada correctamente. Estado NORMAL.");
            }

            txtValorMedicion.setText("");
            
        } catch (NumberFormatException e) {
            areaResultados.setText("Error: el valor de la medicion debe ser numerico.");
        }
    }

    private void generarMedicionesAleatorias() {
        try {
            Sensor sensor = (Sensor) cmbSensores.getSelectedItem();

            if (sensor == null) {
                areaResultados.setText("Debe seleccionar un sensor.");
                return;
            }

            int cantidad = Integer.parseInt(txtCantidadAleatoria.getText());

            if (cantidad <= 0) {
                areaResultados.setText("La cantidad debe ser mayor a cero.");
                return;
            }

            int alertasGeneradas = sistema.generarMedicionesAleatorias(
                    sensor.getCodigo(), cantidad);

            areaResultados.setText("Se generaron " + cantidad + " mediciones aleatorias.\n"
                    + "Sensor: " + sensor.getNombre() + "\n"
                    + "Alertas generadas: " + alertasGeneradas + "\n\n"
                    + sistema.obtenerEstadisticas(sensor.getCodigo()));

            txtCantidadAleatoria.setText("");
            
        } catch (NumberFormatException e) {
            areaResultados.setText("Error: la cantidad debe ser un numero entero.");
        }
    }
    
    private void mostrarEstadisticas() {
        Sensor sensor = (Sensor) cmbSensores.getSelectedItem();

        if (sensor == null) {
            areaResultados.setText("Debe seleccionar un sensor.");
            return;
        }

        areaResultados.setText(sistema.obtenerEstadisticas(sensor.getCodigo()));
    }

    private void verMediciones() {
        Sensor sensor = (Sensor) cmbSensores.getSelectedItem();

        if (sensor == null) {
            areaResultados.setText("Debe seleccionar un sensor.");
            return;
        }

        areaResultados.setText(sensor.obtenerHistorialMediciones());
    }
    
    private void guardarDatos() {
        try {
            archivoDatos.guardarSistema(sistema);
            areaResultados.setText("Datos guardados correctamente.");
        } catch (Exception e) {
            areaResultados.setText("Error al guardar datos: " + e.getMessage());
        }
    }

    private void cargarDatos() {
        try {
            sistema = archivoDatos.cargarSistema();
            actualizarComboSensores();
            areaResultados.setText("Datos cargados correctamente.");
        } catch (Exception e) {
            areaResultados.setText("Error al cargar datos: " + e.getMessage());
        }
    }

    private void actualizarComboSensores() {
        cmbSensores.removeAllItems();

        for (Sensor sensor : sistema.getSensores()) {
            cmbSensores.addItem(sensor);
        }
    }

    private void verAlertas() {
        Sensor sensorSeleccionado = (Sensor) cmbSensores.getSelectedItem();

        if (sensorSeleccionado == null) {
            areaResultados.setText("Debe seleccionar un sensor.");
            return;
        }

        String texto = "Alertas del sensor: " + sensorSeleccionado.getNombre() + "\n\n";
        boolean hayAlertas = false;

        for (Alerta alerta : sistema.getAlertas()) {
            if (alerta.getSensor().getCodigo().equals(sensorSeleccionado.getCodigo())) {
                texto += alerta + "\n";
                hayAlertas = true;
            }
        }

        if (!hayAlertas) {
            texto += "No hay alertas registradas para este sensor.";
        }

        areaResultados.setText(texto);
    }

    private void eliminarSensor() {
        Sensor sensor = (Sensor) cmbSensores.getSelectedItem();

        if (sensor == null) {
            areaResultados.setText("Debe seleccionar un sensor para eliminar.");
            return;
        }

        int opcion = JOptionPane.showConfirmDialog(
                this,
                "¿Desea eliminar el sensor seleccionado?\n" + sensor.getNombre(),
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION
        );

        if (opcion == JOptionPane.YES_OPTION) {
            boolean eliminado = sistema.eliminarSensor(sensor.getCodigo());

            if (eliminado) {
                actualizarComboSensores();
                areaResultados.setText("Sensor eliminado correctamente.");
            } else {
                areaResultados.setText("No se pudo eliminar el sensor.");
            }
        }
    }

    private void verSensores() {
        areaResultados.setText(sistema.obtenerListadoSensores());
    }
    
    private void limpiarCampos() {
        txtCodigo.setText("");
        txtNombre.setText("");
        txtUnidad.setText("");
        txtMinimo.setText("");
        txtMaximo.setText("");
        txtValorMedicion.setText("");
        txtCantidadAleatoria.setText("");
        areaResultados.setText("");
    }

    private void actualizarUnidadTipo() {
        String tipo = cmbTipoSensor.getSelectedItem().toString();

        switch (tipo) {
            case "Temperatura":
                txtUnidad.setText("°C");
                txtUnidad.setEditable(false);
                break;
            case "Humedad":
                txtUnidad.setText("%");
                txtUnidad.setEditable(false);
                break;
            case "Voltaje":
                txtUnidad.setText("V");
                txtUnidad.setEditable(false);
                break;
            case "Corriente":
                txtUnidad.setText("A");
                txtUnidad.setEditable(false);
                break;
            default:
                txtUnidad.setText("");
                txtUnidad.setEditable(true);
                break;
        }
    }
    
    public static void main(String[] args) {
        VentanaPrincipal ventana = new VentanaPrincipal();
        ventana.setVisible(true);
    }
}
