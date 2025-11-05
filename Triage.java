package org.example;

import java.util.*;

public class Triage {
    private PriorityQueue<Paciente> colaPacientes;
    private Stack<Paciente> historial;
    private List<Paciente> atendidos;

    public Triage() {
        this.colaPacientes = new PriorityQueue<>(Comparator.comparingInt(Paciente::getPrioridad)
                .thenComparing(Paciente::getHoraLlegada));
        this.historial = new Stack<>();
        this.atendidos = new ArrayList<>();
    }

    public void registrarPaciente(String nombre, int prioridad) {
        Paciente paciente = new Paciente(nombre, prioridad);
        colaPacientes.add(paciente);
    }

    public Paciente verSiguiente() {
        return colaPacientes.peek();
    }

    public Paciente atender() {
        Paciente paciente = colaPacientes.poll();
        if (paciente != null) {
            atendidos.add(paciente);
            historial.push(paciente);
        }
        return paciente;
    }

    public void mostrarContadores() {
        long rojo = atendidos.stream().filter(p -> p.getPrioridad() == 1).count();
        long amarillo = atendidos.stream().filter(p -> p.getPrioridad() == 2).count();
        long verde = atendidos.stream().filter(p -> p.getPrioridad() == 3).count();

        System.out.println("Contadores:");
        System.out.println("Rojo: " + rojo);
        System.out.println("Amarillo: " + amarillo);
        System.out.println("Verde: " + verde);
    }

    public void deshacerAtencion() {
        if (!historial.isEmpty()) {
            Paciente paciente = historial.pop();
            colaPacientes.add(paciente);
            atendidos.remove(paciente);
        }
    }

    public void reporte() {
        System.out.println("Pacientes atendidos:");
        atendidos.forEach(System.out::println);

        System.out.println("Pacientes en espera:");
        colaPacientes.forEach(System.out::println);
    }
}
