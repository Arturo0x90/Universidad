/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestionclub;
import Fecha.Fecha;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
/**
 *
 * @author Pedro
 */
public class Partido {
    //ATRIBUTOS
    private String e_local;

    public String getE_local() {
        return e_local;
    }

    public String getE_visit() {
        return e_visit;
    }

    public boolean isLocal() {
        return local;
    }

    public void setLocal(boolean local) {
        this.local = local;
    }

    public Jugador[] getConcovados() {
        return concovados;
    }

    public void setConcovados(Jugador[] concovados) {
        this.concovados = concovados;
    }

    public int getG_local() {
        return g_local;
    }

    public int getG_visit() {
        return g_visit;
    }

    public Fecha getFecha() {
        return fecha;
    }
    private String e_visit;
    private int g_local;
    private int g_visit;
    private boolean local; //true para local, false para visitante
    private Fecha fecha;
    private Jugador[] concovados; //16 Locales + 16 Visitantes
    public Partido(String equipo_local, String equipo_visitante, Jugador[] jugadores, Fecha fecha, int g_local, int g_visit, boolean local){
        this.concovados = jugadores;
        this.e_local = equipo_local;
        this.e_visit = equipo_visitante;
        this.fecha = fecha;
        this.g_local = g_local;
        this.g_visit = g_visit;
        this.local = local;
    }
    
    public static List<Partido> filtrarPorEquipo(String nombreEquipo, List<Partido> listaPartidos){
        Iterator<Partido> iterador = listaPartidos.iterator();
        List<Partido> listaTemporal = new LinkedList<>();
        Partido partido_a;
        for(;iterador.hasNext();){/*Usamos (LA INTERFAZ) iterator*/
            partido_a = iterador.next();
            if(partido_a.e_local.equals(nombreEquipo) || partido_a.e_visit.equals(nombreEquipo)){
                listaTemporal.add(partido_a);
            }
        }
        return listaTemporal;
    }
    
    @Override
    public String toString(){
        return "\nEquipo visitante:" + this.e_visit
                + "\nEquipo local: " + this.e_local
                + "\nGoles visitante:" + this.g_visit
                + "\nGoles locales: " + this.g_local
                + "\nFecha:" + this.fecha.toString();
    }
    
}
