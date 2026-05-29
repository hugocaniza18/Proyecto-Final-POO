/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package monitoreosensores.modelo;

/**
 *
 * @author User
 */
public class SensorPersonalizado extends Sensor{

    private String tipoPersonalizado;

    public SensorPersonalizado(String codigo, String nombre, String unidad, String tipoPersonalizado, double valorMinimo, double valorMaximo){
        
        super(codigo, nombre, unidad, valorMinimo, valorMaximo);
        
        this.tipoPersonalizado = tipoPersonalizado;
    }

    public String getTipoPersonalizado(){
        return tipoPersonalizado;
    }

    public void setTipoPersonalizado(String tipoPersonalizado){
        this.tipoPersonalizado = tipoPersonalizado;
    }

    @Override
    public String obtenerTipo(){
        return tipoPersonalizado;
    }
}
