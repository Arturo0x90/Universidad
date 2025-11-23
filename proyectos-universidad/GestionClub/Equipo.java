/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestionclub;

/**
 *
 * @author Pedro
 */
public class Equipo {
    //ATRIBUTOS
    private final String nombre;
    protected Jugador[] listaj = new Jugador[16]; //11 Titulares + 5 Cambios, se debe poder modificar (Cambios de jugadores)

    public String getNombre() {
        return nombre;
    }
    
    public Equipo(String nombre){
        this.nombre = nombre;
    }
    
}
