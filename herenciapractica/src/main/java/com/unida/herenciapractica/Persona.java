
package com.unida.herenciapractica;
/**
 *
 * @author ortiz
 */
public class Persona {
    protected String nombre;
    protected String apellido;
    protected String edad;
    protected String cedula;

    public Persona(){
        this.nombre = "nada";
        this.apellido = "nada";
        this.edad = "nada";
        this.cedula = "nada";
    }
    
    public Persona(String nombre, String apellido, String edad, String cedula) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.cedula = cedula;
    }
    
    @Override
    public String toString(){
        return "\nNombre; " + nombre + "\nApellido; " + apellido + "\nEdad;" + edad + "\nCedula;" + cedula;
    }
    
}
