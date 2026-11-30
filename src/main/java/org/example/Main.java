package org.example;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Map<Integer, Departamento> departamentos = new LinkedHashMap<>();
        departamentos.put(1, new Departamento("Ventas"));
        departamentos.put(2, new Departamento("Tecnologia"));
        departamentos.put(3, new Departamento("Recursos Humanos"));

        ArrayList<Empleado> todosEmpleados = new ArrayList<>();
        int opcion;

        do {
            System.out.println("\n=== MENU SISTEMA DE EMPLEADOS ===");
            System.out.println("1. Agregar Empleado Permanente");
            System.out.println("2. Agregar Empleado Temporal");
            System.out.println("3. Mostrar resumen por departamento y general");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            if (opcion == 1 || opcion == 2) {
                System.out.println("Seleccione departamento:");
                for (Map.Entry<Integer, Departamento> entry : departamentos.entrySet()) {
                    System.out.println(entry.getKey() + ". " + entry.getValue().getNombreDepartamento());
                }
                System.out.print("Opcion: ");
                int deptoOp = sc.nextInt();
                sc.nextLine();

                Departamento deptoSeleccionado = departamentos.get(deptoOp);
                if (deptoSeleccionado == null) {
                    System.out.println("Departamento invalido.");
                    continue;
                }

                System.out.print("ID del empleado: ");
                String id = sc.nextLine();
                System.out.print("Nombre: ");
                String nombre = sc.nextLine();

                Empleado nuevo;
                if (opcion == 1) {
                    System.out.print("Salario base: ");
                    double salarioBase = sc.nextDouble();
                    System.out.print("Anios de servicio: ");
                    int anios = sc.nextInt();
                    sc.nextLine();
                    nuevo = new EmpleadoPermanente(id, nombre, deptoSeleccionado.getNombreDepartamento(), salarioBase, anios);
                } else {
                    System.out.print("Tarifa por hora: ");
                    double tarifa = sc.nextDouble();
                    System.out.print("Horas trabajadas: ");
                    int horas = sc.nextInt();
                    sc.nextLine();
                    nuevo = new EmpleadoTemporal(id, nombre, deptoSeleccionado.getNombreDepartamento(), tarifa, horas);
                }

                deptoSeleccionado.agregarEmpleado(nuevo);
                todosEmpleados.add(nuevo);
                System.out.println("Empleado registrado en " + deptoSeleccionado.getNombreDepartamento() + ".");

            } else if (opcion == 3) {
                System.out.println();
                Departamento mayorNomina = null;
                double nominaEmpresa = 0;
                double bonificacionesEmpresa = 0;

                for (Departamento depto : departamentos.values()) {
                    depto.mostrarResumen();
                    nominaEmpresa += depto.calcularNominaDepartamento();
                    bonificacionesEmpresa += depto.calcularBonificacionTotal();

                    if (mayorNomina == null || depto.calcularNominaDepartamento() > mayorNomina.calcularNominaDepartamento()) {
                        mayorNomina = depto;
                    }
                }

                ArrayList<Empleado> ordenados = new ArrayList<>(todosEmpleados);
                ordenados.sort((e1, e2) -> Double.compare(e2.calcularSalario(), e1.calcularSalario()));

                System.out.println("=== RESUMEN GENERAL ===");
                if (mayorNomina != null) {
                    System.out.printf("Departamento con mayor nomina: %s ($%,.2f)%n%n",
                            mayorNomina.getNombreDepartamento(), mayorNomina.calcularNominaDepartamento());
                }

                System.out.println("Top 3 empleados mejor pagados de toda la empresa:");
                int limiteTop = Math.min(3, ordenados.size());
                for (int i = 0; i < limiteTop; i++) {
                    Empleado e = ordenados.get(i);
                    System.out.printf("%d. %s (%s) - $%,.2f%n",
                            (i + 1), e.getNombre(), e.getDepartamento(), e.calcularSalario());
                }

                System.out.printf("%nTotal nomina empresa: $%,.2f%n", nominaEmpresa);
                System.out.printf("Total bonificaciones empresa: $%,.2f%n", bonificacionesEmpresa);
            } else if (opcion != 4) {
                System.out.println("Opcion invalida.");
            }

        } while (opcion != 4);

        sc.close();
    }
}