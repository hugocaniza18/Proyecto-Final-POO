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
    }
    
    private void inicializarComponentes(){

        JLabel lblTitulo = new JLabel("Sistema de Monitoreo y Analisis de Sensores");
        lblTitulo.setBounds(230, 10, 400, 30);
        add(lblTitulo);

        JLabel lblTipo = new JLabel("Tipo:");
        lblTipo.setBounds(30, 60, 100, 25);
        add(lblTipo);

        cmbTipoSensor = new JComboBox<>();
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
        btnAgregarSensor.setBounds(80, 275, 160, 30);
        add(btnAgregarSensor);

        JLabel lblSensorMedicion = new JLabel("Sensor:");
        lblSensorMedicion.setBounds(350, 60, 100, 25);
        add(lblSensorMedicion);

        cmbSensores = new JComboBox<>();
        cmbSensores.setBounds(430, 60, 250, 25);
        add(cmbSensores);

        JLabel lblValor = new JLabel("Valor:");
        lblValor.setBounds(350, 95, 100, 25);
        add(lblValor);

        txtValorMedicion = new JTextField();
        txtValorMedicion.setBounds(430, 95, 120, 25);
        add(txtValorMedicion);

        JButton btnRegistrarMedicion = new JButton("Registrar medicion");
        btnRegistrarMedicion.setBounds(350, 135, 180, 30);
        add(btnRegistrarMedicion);

        JButton btnEstadisticas = new JButton("Mostrar estadisticas");
        btnEstadisticas.setBounds(540, 135, 180, 30);
        add(btnEstadisticas);

        JButton btnGuardar = new JButton("Guardar datos");
        btnGuardar.setBounds(350, 180, 180, 30);
        add(btnGuardar);

        JButton btnCargar = new JButton("Cargar datos");
        btnCargar.setBounds(540, 180, 180, 30);
        add(btnCargar);

        areaResultados = new JTextArea();
        areaResultados.setEditable(false);

        JScrollPane scroll = new JScrollPane(areaResultados);
        scroll.setBounds(30, 330, 720, 200);
        add(scroll);

        btnAgregarSensor.addActionListener(e -> agregarSensor());
        btnRegistrarMedicion.addActionListener(e -> registrarMedicion());
        btnEstadisticas.addActionListener(e -> mostrarEstadisticas());
        btnGuardar.addActionListener(e -> guardarDatos());
        btnCargar.addActionListener(e -> cargarDatos());
    }

    private void agregarSensor(){
        try {
            String tipo = cmbTipoSensor.getSelectedItem().toString();
            String codigo = txtCodigo.getText();
            String nombre = txtNombre.getText();
            String unidad = txtUnidad.getText();
            double minimo = Double.parseDouble(txtMinimo.getText());
            double maximo = Double.parseDouble(txtMaximo.getText());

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
                    sensor = new SensorPersonalizado(codigo, nombre, tipo, unidad, minimo, maximo);
                    break;
            }

            sistema.agregarSensor(sensor);
            actualizarComboSensores();

            areaResultados.setText("Sensor agregado correctamente:\n" + sensor);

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

        } catch (NumberFormatException e) {
            areaResultados.setText("Error: el valor de la medicion debe ser numerico.");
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

    public static void main(String[] args) {
        VentanaPrincipal ventana = new VentanaPrincipal();
        ventana.setVisible(true);
    }
}
