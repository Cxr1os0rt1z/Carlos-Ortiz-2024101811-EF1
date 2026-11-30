package com.unida.polimorfismopractica;
/**
 *
 * @author ortiz
 */
public class SalarioObreroPorHora extends obrero {
    private int horastrabajadas;
    private double salarioporhora;

    public SalarioObreroPorHora(int horastrabajadas, double salarioporhora, String nombre, String apellido, int edad) {
        super(nombre, apellido, edad);
        this.horastrabajadas = horastrabajadas;
        this.salarioporhora = salarioporhora;
    }
    @Override
    public  double calcularSueldo(){
        return horastrabajadas * salarioporhora;
    }
    
}