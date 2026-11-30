package com.unida.polimorfismopractica;
/**
 *
 * @author ortiz
 */
public class SalarioObreroFijo extends obrero {
    private double sueldominimo;

    public SalarioObreroFijo(double sueldominimo, String nombre, String apellido, int edad) {
        super(nombre, apellido, edad);
        this.sueldominimo = sueldominimo;
    }
    @Override
    public double calcularSueldo(){
        return sueldominimo;
    }
}
