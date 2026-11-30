
package com.unida.herenciapractica;

/**
 *
 * @author ortiz
 */
public class Trabajador extends Persona{
    private String puesto;
    private double salario;
    private String jefe;
    private String horario;

    public Trabajador(String puesto, double salario, String jefe, String horario, String nombre, String apellido, String edad, String cedula) {
        super(nombre, apellido, edad, cedula);
        this.puesto = puesto;
        this.salario = salario;
        this.jefe = jefe;
        this.horario = horario;
    }
    
    @Override
    public String toString(){
        return super.toString() + "\nPuesto; " + puesto + "\nSalario; " + salario + "\nJefe; " + jefe + "\nHorario " + horario;
        
    }
}
