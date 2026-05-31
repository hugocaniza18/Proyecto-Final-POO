/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package monitoreosensores.modelo;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
/**
 *
 * @author User
 */
public class Medicion implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private double valor;
    private LocalDateTime fechaHora;

    public Medicion(double valor) {
        this.valor = valor;
        this.fechaHora = LocalDateTime.now();
    }
    
    public double getValor(){
        return valor;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    @Override
    public String toString() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        
        return "Valor: " + String.format("%.2f", valor) + " | Fecha y hora: " + fechaHora.format(formato);
    }
}
