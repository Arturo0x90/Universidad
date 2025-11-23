/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestionclub;

/**
 *
 * @author Pedro
 */
public class Tecnico<T> extends Persona {
    //ATRIBUTOS
    private String puesto;
    private String especialidad;
    //METODOS
    //GETTERS
    public String getPuesto() {
        return puesto;
    }

    public String getEspecialidad() {
        return especialidad;
    }
    //SETTERS
    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
    //CONSTRUCTORES
    public Tecnico(String puesto, String especialidad, String dni, String nombre, int telefono) {
        super(dni, nombre, telefono, true);
        this.puesto = puesto;
        this.especialidad = especialidad;
    }
    
    
    @Override
    public String toString(){
            return super.toString()
            + "\nPUESTO: " + this.puesto
            + "\nESPECIALIDAD: " + this.especialidad;

    }
    
    public void copiaProfunda(Tecnico tecnico){
        this.puesto = tecnico.puesto;
        this.telefono = tecnico.telefono;
        this.nombre = tecnico.nombre;
        this.especialidad = tecnico.especialidad;  
    }
    
    @Override
    public <T>void modificar(T persona){
        
        if(persona instanceof Tecnico){/*Hay que revisar que sea un tecnico, ya que podria soltar una excepcion. Independientemente
            de que en otras partes del codigo ya se haga esa comprobacion la añado aqui.*/
            Tecnico tecnico = (Tecnico)persona;
            this.copiaProfunda(tecnico);
        }
    }
}
