package com.unida.polimorfismopractica;
/**
 *
 * @author ortiz
 */
public abstract class obrero {
    protected String nombre;
    protected String apellido;
    protected int edad;
    
    public obrero(String nombre, String apellido, int edad){
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public int getEdad() {
        return edad;
    }

    
    
   public abstract double calcularSueldo();
       
}
