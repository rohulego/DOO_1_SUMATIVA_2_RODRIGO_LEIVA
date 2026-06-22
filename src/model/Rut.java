
package model;


public class Rut {
    
    private String numero;
    
    public Rut (String numeroRUT){
    
        //validación simple
        if (!numeroRUT.matches("[0-9]+-[0-9kK]")){
            throw new IllegalArgumentException("Formato de RUT no válido");
        }
        this.numero = numeroRUT;
    }
    
    public String getRut(){return numero;}
      
    @Override
    public String toString(){
        return numero;
    }
}
