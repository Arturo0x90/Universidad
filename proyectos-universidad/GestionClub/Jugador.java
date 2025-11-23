/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestionclub;

/**
 *
 * @author Pedro
 */
public class Jugador extends Persona {
    //ATRIBUTOS
    private String demarcacion;
    private int edad;
    private float valm;
    private boolean estado;
    private int valormercado;
    //METODOS
    //GETTERS
    public String getDemarcacion() {
        return demarcacion;
    }

    public int getEdad() {
        return edad;
    }

    public float getValm() {
        return valm;
    }

    public boolean isEstado() {
        return estado;
    }
    //SETTERS
    public void setDemarcacion(String demarcacion) {
        this.demarcacion = demarcacion;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setValm(float valm) {
        this.valm = valm;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }
    //CONSTRUCTORES
    public Jugador(String demarcacion, int edad, float valm, boolean estado, int valormercado, String dni, String nombre, int telefono) {
        super(dni, nombre, telefono, true);/*Es una persona fisica*/
        this.demarcacion = demarcacion;
        this.edad = edad;
        this.valm = valm;
        this.estado = estado;
        this.valormercado = valormercado;
    }
    
    @Override
    public String toString(){
        return super.toString()
                + "\nEDAD: " + this.edad 
                + "\nDEMARCACION: " + this.demarcacion 
                + "\nESTADO (ES APTO PARA JUGAR): " + this.estado;
    }
    
    public void copiaProfunda(Jugador jugador){
        this.demarcacion = jugador.demarcacion;
        this.telefono = jugador.telefono;
        this.nombre = jugador.nombre;
        this.edad = jugador.edad;
        this.valm = jugador.valm;
        this.estado = jugador.estado;
    }
    
    @Override
    public <T>void modificar(T persona){
        
        if(persona instanceof Jugador){/*Hay que revisar que sea un tecnico, ya que podria soltar una excepcion. Independientemente
            de que en otras partes del codigo ya se haga esa comprobacion la añado aqui.*/
            Jugador jugador = (Jugador)persona;
            this.copiaProfunda(jugador);
        }
    }
    
}
