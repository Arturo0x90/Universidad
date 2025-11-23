/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestionclub;

/**
 *
 * @author Pedro
 */
public class Directivo extends Persona {
    //ATRIBUTOS
    private String cargo;
    //METODOS
    //GETTERS
    public String getCargo() {
        return cargo;
    }
    //SETTERS
    public void setCargo(String cargo) {
        this.cargo = cargo;
    }
    //CONSTRUCTORES
    public Directivo(String cargo, String dni, String nombre, int telefono) {
        super(dni, nombre, telefono, true);/*Es una persona fisica*/
        this.cargo = cargo;
    }
    
    
    @Override 
    public String toString(){
        return super.toString()
                + "\nCARGO: " + this.cargo;
    }
    
    public void copiaProfunda(Directivo directivo){
        this.cargo = directivo.cargo;
        this.telefono = directivo.telefono;
        this.nombre = directivo.nombre;
    }
    
    @Override
    public <T>void modificar(T parametro){/*Parametro generico que va a actuar como metodo copia*/
        
        if(parametro instanceof Directivo){/*Hay que revisar que sea un tecnico, ya que podria soltar una excepcion. Independientemente
            de que en otras partes del codigo ya se haga esa comprobacion la añado aqui.*/
            Directivo directivo = (Directivo)parametro;
            this.copiaProfunda(directivo);
        }
        
    }
    
    
    
}
