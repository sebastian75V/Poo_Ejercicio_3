package org.example;

import java.util.ArrayList;

public class Departamento {
    private String nombreDepartamento;
    private ArrayList<Empleado> empleados;

    public Departamento(String nombreDepartamento) {
        this.nombreDepartamento = nombreDepartamento;
        this.empleados = new ArrayList<>();
    }

    public String getNombreDepartamento() {
        return nombreDepartamento;
    }

    public ArrayList<Empleado> getEmpleados() {
        return empleados;
    }

    public void agregarEmpleado(Empleado e) {
        if (empleados.size() >= 6) {
            System.out.println("El departamento esta lleno (maximo 6 empleados).");
            return;
        }
        empleados.add(e);
    }

    public double calcularNominaDepartamento() {
        double total = 0;
        for (Empleado e : empleados) {
            total += e.calcularSalario();
        }
        return total;
    }

    public double calcularBonificacionTotal() {
        double total = 0;
        for (Empleado e : empleados) {
            total += e.calcularBonificacion();
        }
        return total;
    }

    public int contarEmpleadosPorTipo(String tipo) {
        int contador = 0;
        for (Empleado e : empleados) {
            if (e.getTipoEmpleado().equalsIgnoreCase(tipo)) {
                contador++;
            }
        }
        return contador;
    }

    public Empleado obtenerEmpleadoMejorPagado() {
        Empleado mejor = null;
        for (Empleado e : empleados) {
            if (mejor == null || e.calcularSalario() > mejor.calcularSalario()) {
                mejor = e;
            }
        }
        return mejor;
    }

    public void mostrarResumen() {
        System.out.println("=== DEPARTAMENTO: " + nombreDepartamento.toUpperCase() + " ===");
        System.out.println("Empleados totales: " + empleados.size());
        System.out.println("- Permanentes: " + contarEmpleadosPorTipo("Permanente"));
        System.out.println("- Temporales: " + contarEmpleadosPorTipo("Temporal") + "\n");

        System.out.println("Lista de empleados:");
        for (int i = 0; i < empleados.size(); i++) {
            Empleado e = empleados.get(i);
            System.out.printf("%d. %s (%s) - Salario: $%,.2f - Bonificacion: $%,.2f%n",
                    (i + 1),
                    e.getNombre(),
                    e.getTipoEmpleado(),
                    e.calcularSalario(),
                    e.calcularBonificacion());
        }

        System.out.printf("%nNomina total: $%,.2f%n", calcularNominaDepartamento());
        System.out.printf("Bonificaciones totales: $%,.2f%n", calcularBonificacionTotal());
        Empleado mejor = obtenerEmpleadoMejorPagado();
        if (mejor != null) {
            System.out.printf("Empleado mejor pagado: %s - $%,.2f%n", mejor.getNombre(), mejor.calcularSalario());
        }
        System.out.println("==========================================\n");
    }
}
