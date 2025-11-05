package org.example;

import java.time.LocalDateTime;

public class Paciente {
    private String nombre;
    private int prioridad; // 1: Rojo, 2: Amarillo, 3: Verde
    private LocalDateTime horaLlegada;

    public Paciente(String nombre, int prioridad) {
        this.nombre = nombre;
        this.prioridad = prioridad;
        this.horaLlegada = LocalDateTime.now();
    }

    public String getNombre() {
        return nombre;
    }

    public int getPrioridad() {
        return prioridad;
    }

    public LocalDateTime getHoraLlegada() {
        return horaLlegada;
    }

    @Override
    public String toString() {
        return "Paciente{" +
                "nombre='" + nombre + '\'' +
                ", prioridad=" + prioridad +
                ", horaLlegada=" + horaLlegada +
                '}';
    }
}
