
package model;


public class Recorridos {
    
    private String ruta;
    private String tipo;
    private int valor;
    private Empleado guia;

    public Recorridos() {
    }

    public Recorridos(String ruta, String tipo, int valor, String nombre, String rut) {
        this.ruta = ruta;
        this.tipo = tipo;
        this.valor = valor;
        this.guia = new Empleado (nombre, rut);
    }

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

    public Empleado getGuia() {
        return guia;
    }

    public void setGuia(Empleado guia) {
        this.guia = guia;
    }
    
    @Override
    public String toString(){
        return  "Nombre del tour: " + ruta + "\n" + 
                "Descripción: " + tipo + "\n" + 
                "Valor por persona: $" + valor + "\n" + 
                "Guía a cargo: " + guia + "\n";    
    }

    
    
    
    
    
}
