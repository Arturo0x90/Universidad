/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gestionclub;
import Fecha.Fecha;
import java.util.List;
/**
 *
 * @author Pedro
 */
public class Main {

    public static void main(String[] args) {
        
        GestionClub club = GestionClub.getGestionClub();
        
        
        club.altaDirectivo("cascus", "48756680S", "asd", 622384086);
        club.altaJugador("delantero", 28, 0, true, 50000, "48756680S", "Juan", 622384085);
        club.altaTecnico("Tecnico de luces", "luces", "48756680S", "Juanito golondrinas", 622384084);
        
        List<Persona> listapersonas = club.listado_personal();
        
        for(int a=0;a<listapersonas.size();a++){
            System.out.println(listapersonas.get(a));
        }
        
        String[] jugadores = new String[20];
        jugadores[0] = "asdagdajgdnsg";
        jugadores[1] = "asdagdajgdnsg";
        jugadores[2] = "asdagdajgdnsg";
        
        Fecha fecha_a = new Fecha(27,06,2005);
        
        club.nuevoPartido("Atletic Club", "Madrid", jugadores, jugadores, fecha_a, 3, 1, true);
        
        
        Partido partido_a;
        for(int b=0;b<club.listaPartidos.size();b++){
            partido_a = club.listado_partidos("Madrid").get(b);
            System.out.println(partido_a.toString());
        }
        
       System.out.println(club.generarNomina("Nomina de fin de mes", 632.5f, "48756680S", 2025, "junio"));
       
       
       club.bajaPersona("48756680S", 27, 06, 2025);
       
        listapersonas = club.listado_personal();
        
        for(int x=0;x<listapersonas.size();x++){
            System.out.println(listapersonas.get(x));
        }
       
        /*for(int opt = 0; opt != 5;){
             System.out.println("###MENU###");
             System.out.println("1-Gestion de personal");
             System.out.println("2-Gestion de resultados");
             System.out.println("3-Facturacion");
             System.out.println("4-Listados");
             System.out.println("5-Fin");
             Scanner sc = new Scanner(System.in);
             System.out.println("Opcion: ");
             opt = sc.nextInt();
             switch(opt){
                 case 1:
                     System.out.println("###GESTION DE PERSONAL###");
             System.out.println("1-Alta");
             System.out.println("2-Baja");
             System.out.println("3-Modificacion");
             System.out.println("4-Fin");
             System.out.println("Opcion: ");
             opt = sc.nextInt();
             switch(opt){
                 case 1:
                 case 2:
                 case 3:
                 case 4:
                     return;
             }
                 case 2:
                     System.out.println("###GESTION DE RESULTADOS###");
             System.out.println("1-Registrar");
             System.out.println("2-Fin");
             System.out.println("Opcion: ");
             opt = sc.nextInt();
             switch(opt){
                 case 1:
                 case 2:
                     return;
             }
                 case 3:
                     System.out.println("###FACTURACION###");
             System.out.println("1-Generar nomina");
             System.out.println("2-Fin");
             System.out.println("Opcion: ");
             opt = sc.nextInt();
             switch(opt){
                 case 1:
                 case 2:
                     return;
             }
                 case 4:
                     System.out.println("###LISTADOS###");
             System.out.println("1-Empleados");
             System.out.println("2-Empleados eliminados");
             System.out.println("3-Resultados");
             System.out.println("4-Nominas");
             System.out.println("5-Fin");
             System.out.println("Opcion: ");
             opt = sc.nextInt();
             switch(opt){
                 case 1:
                 case 2:
                 case 3:
                 case 4:
                 case 5:
                     return;
             }
                 case 5:
                     return;
             }
            }*/
    }
}
