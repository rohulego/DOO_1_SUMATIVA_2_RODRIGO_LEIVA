
package service;

import model.*;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;


public class GestorDatos {
    public ArrayList<Recorridos> cargarDatos(String rutaArchivo){
        
        ArrayList<Recorridos> lista = new ArrayList<>();    
        try{
            
            File archivo = new File (rutaArchivo);
            Scanner lector = new Scanner (archivo);
            while(lector.hasNextLine()){
                
                String[] datos = lector.nextLine().split(",");
                if (datos.length == 5){
                                
                    String ruta = datos[0];
                    String tipo = datos[1];
                    int precio = Integer.parseInt(datos[2]);
                    String nombre = datos[3];
                    String rut = datos[4];
                    lista.add(new Recorridos(ruta, tipo, precio, nombre, rut));
                }
            }
            lector.close();       
        }catch(Exception e){
            
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
        return lista;
    } 
    
}     
