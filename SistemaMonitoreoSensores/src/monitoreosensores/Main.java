/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package monitoreosensores;

import monitoreosensores.modelo.*;
import monitoreosensores.persistencia.ArchivoDatos;
import monitoreosensores.servicio.SistemaSensores;
/**
 *
 * @author User
 */
public class Main {

    public static void main(String[] args) {

        try {
            SistemaSensores sistema = new SistemaSensores();

            Sensor sensor1 = new SensorTemperatura("T001", "Temperatura Motor", 10, 80);
            Sensor sensor2 = new SensorVoltaje("V001", "Voltaje Fuente", 3, 12);

            sistema.agregarSensor(sensor1);
            sistema.agregarSensor(sensor2);

            sistema.registrarMedicion("T001", 25);
            sistema.registrarMedicion("T001", 90);
            sistema.registrarMedicion("V001", 5);

            ArchivoDatos archivo = new ArchivoDatos("datos/sensores.dat");

            archivo.guardarSistema(sistema);

            SistemaSensores sistemaCargado = archivo.cargarSistema();

            System.out.println("Datos cargados correctamente.\n");
            System.out.println(sistemaCargado.obtenerEstadisticas("T001"));

            System.out.println("\nAlertas cargadas:");
            for (Alerta alerta : sistemaCargado.getAlertas()) {
                System.out.println(alerta);
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
