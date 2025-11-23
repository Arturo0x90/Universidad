/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestionclub;
import Fecha.Fecha;
/**
 *
 * @author Pedro
 */
public abstract class Persona implements Comparable<Persona>{
    //ATRIBUTOS
    private final String dni;
    protected boolean fisica;
    protected String nombre;
    protected int telefono;
    protected boolean borrado;
    protected Fecha fechaBorrado;
    public static int cantidadPersonas;
    private int id;

    public int getId() {
        return id;
    }
    
    public String getDni() {
        return dni;
    }

    //CONSTRUCTORES
    public Persona(String dni, String nombre, int telefono, boolean fisica) {
        this.dni = dni;
        this.nombre = nombre;
        this.telefono = telefono;
        this.fisica = fisica;
    }
    
    @Override
    public String toString(){
       String textoBaja = "\n¡ATENCION!\nESTA PERSONA ESTA DADA DE BAJA\n";
       if(this.borrado==false){
           textoBaja="";
       }
       return  textoBaja
               + "NOMBRE: " + this.nombre
               + "\nDNI: \n" + this.dni
               + "\nTELEFONO: " + this.telefono;
               
    }
    
    public void darDeBaja(Fecha fecha){
        this.borrado = true;
        fechaBorrado = fecha;
    }
    
    public void darDeAlta(){
        this.borrado = false;
        
    }
    
    public abstract <T> void modificar(T persona);
    
    @Override
    public int compareTo(Persona personaComparar) {
        // Compare books based on their publication year
        return this.dni.compareTo(personaComparar.dni);
    }
    
}
