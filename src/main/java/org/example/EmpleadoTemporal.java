package org.example;

public class EmpleadoTemporal extends Empleado {
    private double tarifaPorHora;
    private int horasTrabajadas;

    public EmpleadoTemporal(String id, String nombre, String departamento, double tarifaPorHora, int horasTrabajadas) {
        super(id, nombre, departamento);
        setTarifaPorHora(tarifaPorHora);
        setHorasTrabajadas(horasTrabajadas);
    }

    public double getTarifaPorHora() {
        return tarifaPorHora;
    }

    public void setTarifaPorHora(double tarifaPorHora) {
        if (tarifaPorHora > 0) {
            this.tarifaPorHora = tarifaPorHora;
        }
    }

    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public void setHorasTrabajadas(int horasTrabajadas) {
        if (horasTrabajadas >= 0) {
            this.horasTrabajadas = horasTrabajadas;
        }
    }

    @Override
    public double calcularSalario() {
        return tarifaPorHora * horasTrabajadas;
    }

    @Override
    public double calcularBonificacion() {
        return calcularSalario() * 0.05;
    }

    @Override
    public String getTipoEmpleado() {
        return "Temporal";
    }
}
