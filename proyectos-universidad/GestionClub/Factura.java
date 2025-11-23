/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestionclub;

/**
 *
 * @author Pedro
 */
public class Factura {
    private final int codigo;
    private float cantidad;
    protected static int serie_facturas;/*No le pongo cantidad total de facturas debido a que es posible que al borrar un equipo o algo, se libere esa memoria y 
no corresponderia con el nombre ya que habrian menos. Esta diseñado para ser un numero serie y que sea unico
*/
    Cliente cliente;
    private String fechap;
    private Concepto concepto;
    //METODOS
    //SETTERS


    public void setCantidad(float cantidad) {
        this.cantidad = cantidad;
    }

    public void setFechap(String fechap) {
        this.fechap = fechap;
    }
    
    //GETTERS
    public int getCodigo() {
        return codigo;
    }

    public float getCantidad() {
        return cantidad;
    }

    public String getFechap() {
        return fechap;
    }
    //CONSTRUCTORES
    public Factura(float cantidad, String fechap, String concepto, Cliente cliente) {
        this.cliente = cliente; /*AQUI LO HAGO POR REFERENCIA POR UNA SIMPLE CUESITON. SI ALOJO OTRO CLIENTE MAS, OTRA PERSONA MAS ESTARA SIENDO CREADA. LOS CLIENTES SON UNA LISTA QUE NO SE PUEDE BORRAR, ASI QUE NUNCA SE QUEDARA DESREFERENCIADO.*/
        this.codigo = serie_facturas;
        serie_facturas++;
        this.cantidad = cantidad;
        this.fechap = fechap;
        this.concepto = new Concepto(concepto, cantidad);
    }
    
}
