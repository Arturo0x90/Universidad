/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestionclub;
import java.util.Scanner;
import java.util.LinkedList;
import java.util.Map;
import java.util.HashMap;
import Fecha.Fecha;
import java.util.Collections;
import java.util.List;
/**
 *
 * @author A00M
 */
public class GestionClub {
    protected List<Persona> listaPersonas = new LinkedList<>();
    protected LinkedList<Partido> listaPartidos = new LinkedList<>();/*Lista de los partidos que ha jugado NUESTRO club*/
    protected List<Nomina> listaNominas = new LinkedList<>();
    
    
    
    Map<String, Partido> mapaPartidosVisitante = new HashMap<>();
    Map<String, Partido> mapaPartidosLocal = new HashMap<>();
    boolean personasOrdenado, partidosOrdenado, equiposOrdenado, nominasOrdenado;
    Map<String, Persona> mapaPersonas = new HashMap<>();
    Map<String, Equipo> mapaEquipos = new HashMap<>();
    
    private static GestionClub GestionClub_p;
    
    private GestionClub(){
        /*La hacemos privada para que no se pueda crear el metodo sin usar la funcion getGestionClub*/
    }
    
    public static GestionClub getGestionClub(){
        if(GestionClub_p == null){
            GestionClub_p = new GestionClub();
        }
            return GestionClub_p;
    }
    /*
    public void modificarPersona(Persona persona){
        Scanner sc = new Scanner(System.in);
        Persona personaModificada = null;
        if(persona instanceof Tecnico){
            System.out.println("Introduce en orden: "
                    + "\n1.) Nuevo puesto"
                    + "\n1.) Nueva especialidad"
                    + "\n1.) Nuevo nombre"
                    + "\n2.) Nuevo telefono"
            );
            personaModificada = new Tecnico(sc.next(), sc.next(), null, sc.next(), sc.nextInt());
        }
        if(persona instanceof Jugador){
            System.out.println("Introduce en orden: "
                    + "\n1.) Nueva demarcacion"
                    + "\n2.) Nueva edad"
                    + "\n3.) Nuevo valm"
                    + "\n4.) Nuevo estado (true / false -> puede seguir jugando / no puede seguir jugando)"
                    + "\n5.) Nuevo nombre"
                    + "\n6.) Nuevo telefono"
            );
            personaModificada = new Jugador(sc.next(), sc.nextInt(), sc.nextFloat(), sc.nextBoolean(),sc.nextInt(), null, sc.next(), sc.nextInt());
            
        }
        if(persona instanceof Directivo){
            System.out.println("Introduce en orden: "
                    + "\n1.) Nuevo cargo"
                    + "\n2.) Nuevo nombre"
                    + "\n3.) Nuevo telefono"
            );
            personaModificada = new Directivo(sc.next(), null, sc.next(), sc.nextInt());
  
        }

        persona.modificar(personaModificada); 
        
    }
    
    public Persona devolverPersona(int numero){
        if(numero > listaPersonas.size()){
            return null;
        }
        else{
            return this.listaPersonas.get(numero);
        }
    }
    */
    
    public void modificarPersona(String dni, Persona persona){
        Persona personaModificar = mapaPersonas.get(dni);
        /*hacemos un modificado completo, no sobreescribimos un objeto con otro*/
        
        personaModificar.modificar(persona);
        
    }
    
    public Jugador nombreaJugador(String nombre){
        Jugador jugador_t;
            if((jugador_t = (Jugador)mapaPersonas.get(nombre)) != null){
                 return jugador_t;
            }else{
                return null;
            }
    }
    
    
    /*FUNCIONES CREAR PERSONAS*/
    
    public void altaJugador(String demarcacion, int edad, float valm, boolean estado, int valorjugador, String dni, String nombre, int telefono){
        Jugador jugadorNuevo = new Jugador(demarcacion, edad, valm, estado, valorjugador, dni, nombre, telefono);
        listaPersonas.add(jugadorNuevo);
        mapaPersonas.put(dni, jugadorNuevo);
    }
    
    public void altaDirectivo(String cargo, String dni, String nombre, int telefono){
        Directivo directivoNuevo = new Directivo(cargo, dni, nombre, telefono);
        listaPersonas.add(directivoNuevo);
        mapaPersonas.put(dni, directivoNuevo);
    }
    
    public void altaTecnico(String puesto, String especialidad, String dni, String nombre, int telefono){
        Tecnico tecnicoNuevo = new Tecnico(puesto, especialidad, dni, nombre, telefono);
        listaPersonas.add(tecnicoNuevo);
        mapaPersonas.put(dni, tecnicoNuevo);
    }
    /*FIN FUNCIONES CREAR PERSONAS*/
    
    
    /*BUSCAR PERSONAS, EQUIPO Y PARTIDO (CON CLAVE STRING)*/
    
    public Persona buscarpersona(String dni){
        return mapaPersonas.get(dni);
    }
    
    public Equipo buscarEquipo(String nombre){
        return mapaEquipos.get(nombre);
    }
    
    /*FIN BUSCAR PERSONAS*/
    
    
    public void bajaPersona(String dni, int dia, int mes, int anio){/*La idea es que para la baja de la persona se use el id autoincrementable en todas las personas, que coincide siempre con su posicion en la lista*/
        
        Persona persona = mapaPersonas.get(dni);
        if(persona == null){
            return;
        }
        Fecha fecha = new Fecha(dia, mes, anio);
        persona.darDeBaja(fecha);
    }
    
    
    
    public void eliminarPersona(String dni){/*La idea es que para la baja de la persona se use el id autoincrementable en todas las personas, que coincide siempre con su posicion en la lista*/
        /*Eliminar a la persona de forma definitiva*/
        Persona persona = buscarpersona(dni);
        if(persona == null){
            return;
        }
        this.listaPersonas.remove(persona);
        
    }
    
    
    /*FUNCIONES CREAR PARTIDO Y EQUIPO*/
    /*Para introducir los jugadores, previamente crear un array y usar la funcion buscapersona para buscarlos con sus dni(s) e introducirlos ya como objetos*/
    public void nuevoEquipo(String nombre, String[] ListaJugadores){
        Equipo nuevoequipo = new Equipo(nombre);
        Persona persona_a;
        for(int a=0;a<16;a++){/*Recorrer listajugadores*/
            /*Si encontramos una persona y ademas es jugador*/
            persona_a = buscarpersona(ListaJugadores[a]);
            if(persona_a != null && persona_a instanceof Jugador)/*Si es un jugador (no vaya a ser que sea directivo)*/
            {
                nuevoequipo.listaj[a] = (Jugador)persona_a;
            }
        }
        mapaEquipos.put(nombre, nuevoequipo);
    }
    
   
    public void nuevoPartido(String idEquipoLocal, String idEquipoVisitante, String[] jugadores_local, String[] jugadores_visitante, Fecha fecha, int g_local, int g_visit, boolean local){
        
        /*Si no existe ya el equipo, lo creamos*/
        Jugador jugador_t;
        Equipo equipo_t;
        int a,b;
        a=0;b=0;
        if((equipo_t = mapaEquipos.get(idEquipoLocal))==null){
            nuevoEquipo(idEquipoLocal, jugadores_local);
        }
        
        if((equipo_t = mapaEquipos.get(idEquipoVisitante))==null){
            nuevoEquipo(idEquipoLocal, jugadores_visitante);
        }
        
        Jugador[] jugadores_totales = new Jugador[40];
        
        /*Ahora buscamos los jugadores y los metemos todos a una lista*/
        
        for(;a<jugadores_local.length;a++){
            if((jugador_t = nombreaJugador(jugadores_local[a])) != null){
                jugadores_totales[a] = jugador_t;
            }
        }
        
        for(;b<jugadores_visitante.length;b++){
                if((jugador_t = nombreaJugador(jugadores_visitante[b])) != null){
                jugadores_totales[a+b] = jugador_t;
            }
        }
        
        Partido partidoCrear = new Partido(idEquipoLocal, idEquipoVisitante, jugadores_totales, fecha, g_local, g_visit, local);
        
        listaPartidos.add(partidoCrear);
    }
    
    /*FIN FUNCIONES CREAR EQUIPO Y PARTIDO*/
    
    /*FUNCION GENERAR NOMINA*/
    public String generarNomina(String desc, float importe, String dni, int anio, String mes){
        /*Devuelve la nomina generada con el formato ya terminado en string. 
        IMPORTANTE: tambien agrega el objeto de la nomina a la lista de nominas generadas.
        */
        Concepto concepto_a = new Concepto(desc, importe);
        Nomina nomina_a = new Nomina(mes, anio, concepto_a, dni);
        listaNominas.add(nomina_a);
        return nomina_a.toString();
    }
    /*FIN FUNCION GENERAR NOMINA*/
    
    
    /*FUNCIONES DEVOLVER LISTAS*/
    
    public List<Persona> listado_personal(){
        Collections.sort(listaPersonas);
        return listaPersonas;
    }
    
    
    public List<Partido> listado_partidos(String equipo){
       List<Partido> lista_partidos = Partido.filtrarPorEquipo(equipo, listaPartidos);
       return lista_partidos;
    }
    
    
    public List<Persona> listado_personal_borrado(){
        List<Persona> personalBorrado = new LinkedList<>();
        for(int a=0;a<listaPersonas.size();a++){
            if(listaPersonas.get(a).borrado==true){
                personalBorrado.add(listaPersonas.get(a));
            }
        }
        return personalBorrado;
    }

    public List<Partido> listado_partidos(){
        return listaPartidos;
    }
    /*FIN FUNCIONES DEVOLVER LISTAS*/
    /*Falts por hacer funciones crearnomina (devuelve factura), 
    crear factura
    */
    
    
}
