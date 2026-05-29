/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package monitoreosensores.modelo;

/**
 *
 * @author User
 */
public class SensorCorriente extends Sensor{

    public SensorCorriente(String codigo, String nombre, double valorMaximo, double valorMinimo){
        super(codigo, nombre, "I", valorMinimo, valorMaximo);
    }

    @Override
    public String obtenerTipo(){
        return "Corriente";
    }
}
