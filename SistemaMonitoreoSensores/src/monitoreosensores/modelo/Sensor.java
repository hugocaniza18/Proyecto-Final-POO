/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package monitoreosensores.modelo;

import java.io.Serializable;
import java.util.ArrayList;

/**
 *
 * @author User
 */
public abstract class Sensor implements Estadisticas, Serializable {
    
    private static final long serialVersionIUD = 1L;
    
    private String codigo;
    private String nombre;
    private String unidad;
    private double valorMinimo;
    private double valorMaximo;
    private ArrayList<Medicion> mediciones;

    public Sensor(String codigo, String nombre, String unidad, double valorMinimo, double valorMaximo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.unidad = unidad;
        this.valorMinimo = valorMinimo;
        this.valorMaximo = valorMaximo;
        this.mediciones = new ArrayList<>();
    }
    
    public Medicion registrarMedicion(double valor){
        
        Medicion medicion = new Medicion(valor);
        mediciones.add(medicion);
        
        return medicion;
    }
    
    public boolean fueraDeRango(double valor){
        
        return valor < valorMinimo || valor > valorMaximo;
    }

    @Override
    public double calcularPromedio(){
        
        if(mediciones.isEmpty()){
            return 0;
        }
        
        double suma = 0;
        
        for(Medicion medicion : mediciones){
            suma += medicion.getValor();
        }
        
        return suma / mediciones.size();
    }
    
    @Override
    public double obtenerValorMaximo(){
        
        if(mediciones.isEmpty()){
            return 0;
        }
        
        double maximo = mediciones.get(0).getValor();
        
        for(Medicion medicion : mediciones){
            
            if(medicion.getValor() > maximo){
                maximo = medicion.getValor();
            }
        }
        
        return maximo;
    }
    
    @Override
    public double obtenerValorMinimo(){
        
        if(mediciones.isEmpty()){
            return 0;
        }
        
        double minimo = mediciones.get(0).getValor();
        
        for(Medicion medicion : mediciones){
            
            if(medicion.getValor() < minimo){
                minimo = medicion.getValor();
            }
        }
        
        return minimo;
    }

    public int obtenerCantidadMediciones(){
        
        return mediciones.size();
    }
    
    public Medicion obtenerUltimaMedicion(){
        
        if(mediciones.isEmpty()){
            return null;
        }
        
        return mediciones.get(mediciones.size() - 1);
    }
    
    public String obtenerHistorialMediciones(){
        
        if(mediciones.isEmpty()){
            return "No hay mediciones registradas";
        }
        
        String historial = "Historial de mediciones del sensor: " + nombre + "\n\n";
        
        for(Medicion medicion : mediciones){
            historial += medicion + "\n";
        }
        return historial;
    }
    
    public String generarEstado(double valor){
       
        if(valor < valorMinimo){
            return "BAJO";
        }
        
        if(valor > valorMaximo){
            return "ALTO";
        }
        
        return "NORMAL";
    }
    
    public abstract String obtenerTipo();
    
    public String getCodigo(){
        return codigo;
    }

    public String getNombre(){
        return nombre;
    }

    public String getUnidad(){
        return unidad;
    }

    public double getValorMinimo(){
        return valorMinimo;
    }

    public double getValorMaximo(){
        return valorMaximo;
    }

    public ArrayList<Medicion> getMediciones(){
        return mediciones;
    }
    
     public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public void setUnidad(String unidad){
        this.unidad = unidad;
    }

    public void setValorMinimo(double valorMinimo){
        this.valorMinimo = valorMinimo;
    }

    public void setValorMaximo(double valorMaximo){
        this.valorMaximo = valorMaximo;
    }

    @Override
    public String toString(){

        return codigo + " - " + nombre + " ( " + obtenerTipo() + " ) ";
    }
}
