/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestionclub;

/**
 *
 * @author A00M
 */
public class Cliente extends Persona{
    public Cliente(String dni, String nombre, int telefono, boolean fisica){
        super(dni, nombre, telefono, fisica);
    }
    
    @Override
    public <T>void modificar(T temporal){
        if(temporal instanceof Cliente){
        Cliente cliente = (Cliente)temporal;
        this.fisica = cliente.fisica;
        this.nombre = cliente.nombre;
        this.telefono = cliente.telefono;
        /*Borrados no existen en un cliente, las facturas son para siemrpe*/
        }

    }
}