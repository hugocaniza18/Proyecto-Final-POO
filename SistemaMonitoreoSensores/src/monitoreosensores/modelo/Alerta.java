/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package monitoreosensores.modelo;

import java.io.Serializable;

/**
 *
 * @author User
 */
public class Alerta implements Serializable{
    
    private static final long serialVersionUID = 1L;
    
    private Sensor sensor;
    private Medicion medicion;
    private String mensaje;
    private String tipoAlerta;
    
    public Alerta(Sensor sensor, Medicion medicion, String mensaje, String tipoAlerta){
        this.sensor = sensor;
        this.medicion = medicion;
        this.mensaje = mensaje;
        this.tipoAlerta = tipoAlerta;
    }
    
    public Sensor getSensor(){
        return sensor;
    }
    
    public Medicion getMedicion(){
        return medicion;
    }
    
    public String getMensaje(){
        return mensaje;
    }

    public String getTipoAlerta() {
        return tipoAlerta;
    }
    
    @Override
    public String toString(){

        return "ALERTA [" + tipoAlerta + "] "
                + mensaje
                + " | Sensor: " + sensor.getNombre()
                + " | Valor: " + String.format("%.2f", medicion.getValor()) + " " + sensor.getUnidad();
    }
}
