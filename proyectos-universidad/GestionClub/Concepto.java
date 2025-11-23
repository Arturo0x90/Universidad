/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestionclub;

/**
 *
 * @author Pedro
 */
public class Concepto {
    //ATRIBUTOS
    protected static int num_conceptos;
    private int codigo;
    private String desc;
    private float importe;
    //METODOS
    //GETTERS
    public int getCodigo() {
        return codigo;
    }

    public String getDesc() {
        return desc;
    }

    public float getImporte() {
        return importe;
    }
    //SETTERS
    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public void setImporte(float importe) {
        this.importe = importe;
    }
    //CONSTRUCTORES
    public Concepto(String desc, float importe) {
        this.codigo = num_conceptos+1;
        num_conceptos++;
        this.desc = desc;
        this.importe = importe;
    }
    
    @Override
    public String toString(){
        return "ID CONCEPTO: " + num_conceptos + "\nIMPORTE: " + importe + "\nDESCRIPCION:" + desc;
    }
    
}
    
        