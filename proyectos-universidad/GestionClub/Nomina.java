/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestionclub;

/**
 *
 * @author Pedro
 */
public class Nomina {
    private String mes;
    private int anno;
    private Concepto conc;
    String dni;
    //METODOS
    //SETTERS
    public void setMes(String mes) {
        this.mes = mes;
    }

    public void setAnno(int anno) {
        this.anno = anno;
    }

    public void setConc(Concepto conc) {
        this.conc = conc;
    }
    
    //GETTERS
    public String getMes() {
        return mes;
    }

    public int getAnno() {
        return anno;
    }

    public Concepto getConc() {
        return conc;
    }
    
    
    public Nomina(String mes, int anno, Concepto conc, String dni) {
        this.mes = mes;
        this.anno = anno;
        this.conc = conc;
        this.dni = dni;
    }
    
    @Override
    public String toString(){
        return "\nNOMINA DE " + mes + "/" + anno  + "\nDNI DEL RECEPTOR: " + this.dni + "\n/*CONCEPTO:*/\n" + this.conc.toString() + "\n/*FIN CONCEPTO*/\n";
    }
}
