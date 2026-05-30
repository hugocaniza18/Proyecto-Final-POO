/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package monitoreosensores.persistencia;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import monitoreosensores.servicio.SistemaSensores;

/**
 *
 * @author User
 */
public class ArchivoDatos {
    
    private String nombreArchivo;
    
    public ArchivoDatos(String nombreArchivo){
        this.nombreArchivo = nombreArchivo;
    }
    
    public void guardarSistema(SistemaSensores sistema) throws IOException{
        
        File archivo = new File(nombreArchivo);
        
        File carpeta = archivo.getParentFile();
        
        if(carpeta != null && !carpeta.exists()){
            carpeta.mkdirs();
        }
        
        try(ObjectOutputStream salida =  new ObjectOutputStream(
                new FileOutputStream(nombreArchivo))){
            
            salida.writeObject(sistema);
        }
    }
    
    public SistemaSensores cargarSistema() throws IOException, ClassNotFoundException{
        
        try (ObjectInputStream entrada = new ObjectInputStream(
                new FileInputStream(nombreArchivo))) {

            return (SistemaSensores) entrada.readObject();
        }
    }
}
