
package app;

import service.GestorDatos;
import model.*;
import java.util.ArrayList;

public class Main {
    
    public static void main(String[] args) {
    
        GestorDatos gestor = new GestorDatos();
        
        ArrayList<Recorridos> misRecorridos = gestor.cargarDatos("Tours.txt");
        
        System.out.println(" --- CATÁLOGO DE TOURS ---");
        for (Recorridos r : misRecorridos){
            System.out.println(r.toString());
        }
    
        System.out.println(" --- FILTRADO POR TIPO: TOURS CULTURALES ---");
        for (Recorridos r : misRecorridos){
        
            if (r.getTipo().equalsIgnoreCase("Cultural")){
                System.out.println("Encontrado: " + r.getRuta());
            }        
        }
        System.out.println("\n --- FILTRADO POR GUÍA A CARGO: RODRIGO LEIVA ---");
        for (Recorridos r : misRecorridos){
        
            if (r.getGuia().getNombre().equalsIgnoreCase("Rodrigo Leiva")){
                System.out.println("Encontrado: " + r.getRuta());
            }
        }
        System.out.println("\n --- FILTRADO POR RUT DE EMPLEADO A CARGO: 12345678-9 ---");
        for (Recorridos r : misRecorridos){
        
            if (r.getGuia().getRut().getRut().equalsIgnoreCase("12345678-9")){
                System.out.println("Encontrado: " + r.getRuta());
            }
        
        }
        
    
    }



    
    
}
