/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package monitoreosensores.servicio;

import java.io.Serializable;
import java.util.ArrayList;
import monitoreosensores.modelo.Alerta;
import monitoreosensores.modelo.Medicion;
import monitoreosensores.modelo.Sensor;
/**
 *
 * @author User
 */
public class SistemaSensores implements Serializable{
    
    private ArrayList<Sensor> sensores;
    private ArrayList<Alerta> alertas;

    public SistemaSensores() {
        sensores = new ArrayList<>();
        alertas = new ArrayList<>();
    }
    
    public void agregarSensor(Sensor sensor){
        sensores.add(sensor);
    }
    
    public boolean eliminarSensor(String codigo){
        Sensor sensor = buscarSensorCodigo(codigo);
        
        if(sensor != null){
            sensores.remove(sensor);
            return true;
        }
        
        return false;
    }
    
    public Sensor buscarSensorCodigo(String codigo){
        for(Sensor sensor : sensores){
            if(sensor.getCodigo().equalsIgnoreCase(codigo)){
                return sensor;
            }
        }
        
        return null;
    }
    
    public Alerta registrarMedicion(String codigoSensor, double valor){
        Sensor sensor = buscarSensorCodigo(codigoSensor);

        if (sensor == null) {
            return null;
        }

        Medicion medicion = sensor.registrarMedicion(valor);
        String estado = sensor.generarEstado(valor);
        
        if (!estado.equals("NORMAL")){
            String mensaje = "Medicion fuera del rango permitido.";

            Alerta alerta = new Alerta(sensor, medicion, mensaje, estado);
            alertas.add(alerta);

            return alerta;
        }

        return null;
    }

    public String obtenerEstadisticas(String codigoSensor){
        Sensor sensor = buscarSensorCodigo(codigoSensor);

        if (sensor == null) {
            return "Sensor no encontrado.";
        }

        if (sensor.obtenerCantidadMediciones() == 0){
            return "El sensor no tiene mediciones registradas.";
        }

        return "Estadisticas del sensor: " + sensor.getNombre()
                + "\nTipo: " + sensor.obtenerTipo()
                + "\nPromedio: " + sensor.calcularPromedio() + " " + sensor.getUnidad()
                + "\nValor minimo registrado: " + sensor.obtenerValorMinimo() + " " + sensor.getUnidad()
                + "\nValor maximo registrado: " + sensor.obtenerValorMaximo() + " " + sensor.getUnidad()
                + "\nCantidad de mediciones: " + sensor.obtenerCantidadMediciones()
                + "\nUltima medicion: " + sensor.obtenerUltimaMedicion();
    }

    public ArrayList<Sensor> getSensores(){
        return sensores;
    }

    public ArrayList<Alerta> getAlertas(){
        return alertas;
    }
}
