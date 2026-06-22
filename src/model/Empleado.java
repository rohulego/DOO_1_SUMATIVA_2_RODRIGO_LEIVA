
package model;

public class Empleado {
    
    private String nombre;
    private Rut rut;

    public Empleado() {
    }

    public Empleado(String nombre, String rut) {
        this.nombre = nombre;
        this.rut = new Rut(rut);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Rut getRut() {
        return rut;
    }

    public void setRut(Rut rut) {
        this.rut = rut;
    }
    
    @Override
    public String toString(){
        return nombre + ", " + rut;   
    }
    
    
}
