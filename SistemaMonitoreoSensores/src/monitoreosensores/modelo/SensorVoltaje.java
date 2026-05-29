/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package monitoreosensores.modelo;

/**
 *
 * @author User
 */
public class SensorVoltaje extends Sensor{

    public SensorVoltaje(String codigo, String nombre, double valorMinimo, double valorMaximo){
        
        super(codigo, nombre, "V", valorMinimo, valorMaximo);
    }

    @Override
    public String obtenerTipo(){
        return "Voltaje";
    } 
}
