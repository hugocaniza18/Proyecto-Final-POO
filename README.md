# Sistema de Monitoreo y Analisis de Sensores

## Descripcion del proyecto

Este proyecto consiste en el desarrollo de un sistema de monitoreo y analisis de sensores implementado en Java utilizando Programacion Orientada a Objetos.

El sistema permite registrar distintos tipos de sensores, almacenar mediciones, generar alertas cuando los valores exceden los limites establecidos y obtener estadisticas basadas en el historial de datos registrados.

El proyecto fue desarrollado como trabajo final de la materia Programacion Orientada a Objetos, aplicando conceptos fundamentales de modelado UML, herencia, polimorfismo, encapsulamiento, persistencia de datos e interfaces graficas.

---

## Problema de ingenieria abordado

En sistemas electronicos e industriales es necesario monitorear continuamente variables obtenidas desde sensores, permitiendo detectar condiciones fuera de rango y realizar seguimiento de las mediciones obtenidas.

El sistema desarrollado simula un entorno de monitoreo de sensores mediante:

* registro de sensores;
* simulacion de mediciones;
* deteccion de alertas;
* almacenamiento de datos;
* analisis estadistico.

---

## Funcionalidades principales

* Registro de sensores predefinidos:

  * Temperatura
  * Humedad
  * Voltaje
  * Corriente

* Registro de sensores personalizados definidos por el usuario.

* Registro manual de mediciones.

* Generacion automatica de mediciones aleatorias para simulacion.

* Generacion de alertas cuando una medicion supera los limites establecidos.

* Visualizacion de:

  * estadisticas;
  * historial de mediciones;
  * alertas;
  * sensores registrados.

* Eliminacion de sensores.

* Persistencia de datos mediante serializacion de objetos.

* Interfaz grafica desarrollada con Swing.

---

## Conceptos de Programacion Orientada a Objetos aplicados

### Herencia

Se implemento una jerarquia de sensores utilizando una clase abstracta `Sensor` y clases derivadas:

* SensorTemperatura
* SensorHumedad
* SensorVoltaje
* SensorCorriente
* SensorPersonalizado

### Polimorfismo

Las clases derivadas sobrescriben metodos utilizando `@Override`.

### Encapsulamiento

Los atributos fueron definidos como privados y se utilizaron metodos getters y setters.

### Abstraccion

Se utilizo la clase abstracta `Sensor`.

### Interfaces

Se implemento la interfaz `Estadisticas`.

### Persistencia

Se implemento almacenamiento y recuperacion de datos utilizando serializacion de objetos y archivos `.dat`.

---

## Tecnologias utilizadas

* Java
* Swing
* NetBeans
* Git y GitHub

---

## Diagrama UML

El diagrama UML del sistema se encuentra en la carpeta:

```text
uml/
```

---

## Capturas del sistema

### Interfaz principal

![Interfaz principal](capturas/interfaz_principal.png)

### Sensor registrado

![Sensor registrado](capturas/sensor_registrado.png)

### Estadísticas

![Estadísticas](capturas/estadisticas.png)

### Mediciones

![Mediciones](capturas/mediciones.png)

### Alertas

![Alertas](capturas/alertas.png)

### Sensores registrados

![Sensores registrados](capturas/sensores_registrados.png)

---

## Ejecucion del proyecto

1. Abrir el proyecto en NetBeans.
2. Ejecutar el proyecto utilizando:

   * Run Project (F6)
3. La aplicacion abrira la ventana principal del sistema.

---

## Estructura del proyecto

```text
PROYECTO-FINAL-POO/
│
├── SistemaMonitoreoSensores/
├── capturas/
├── uml/
└── README.md
```

---

## Autor

Hugo Caniza

Universidad Nacional de Asuncion  
Facultad de Ingenieria  
Programacion Orientada a Objetos