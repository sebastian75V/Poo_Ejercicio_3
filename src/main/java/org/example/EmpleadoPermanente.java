package org.example;

public class EmpleadoPermanente extends Empleado {
    private double salarioBase;
    private int aniosServicio;

    public EmpleadoPermanente(String id, String nombre, String departamento, double salarioBase, int aniosServicio) {
        super(id, nombre, departamento);
        setSalarioBase(salarioBase);
        setAniosServicio(aniosServicio);
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        if (salarioBase > 0) {
            this.salarioBase = salarioBase;
        }
    }

    public int getAniosServicio() {
        return aniosServicio;
    }

    public void setAniosServicio(int aniosServicio) {
        if (aniosServicio >= 0) {
            this.aniosServicio = aniosServicio;
        }
    }

    @Override
    public double calcularSalario() {
        return salarioBase + (aniosServicio * 100);
    }

    @Override
    public double calcularBonificacion() {
        return salarioBase * 0.15;
    }

    @Override
    public String getTipoEmpleado() {
        return "Permanente";
    }
}
