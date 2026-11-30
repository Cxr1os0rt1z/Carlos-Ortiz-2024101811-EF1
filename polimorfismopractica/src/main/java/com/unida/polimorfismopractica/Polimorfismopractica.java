package com.unida.polimorfismopractica;
/**
 *
 * @author ortiz
 */
public class Polimorfismopractica {

    public static void main(String[] args) {
        obrero [] obr = new obrero[2];
        
        obr [0] = new SalarioObreroPorHora(12,200.00,"Carlos","Ortiz",21);
        obr [1] = new SalarioObreroFijo(2400.00,"Carlos","Ortiz",21);
        
        for (obrero br : obr){
            System.out.println("\nObreros:" + "\nNombre" + br.getNombre() + "\nApellido:" + br.getApellido() + "\nEdad:" + br.getEdad() + "\nSueldo:" + br.calcularSueldo());
        }
    }
}
