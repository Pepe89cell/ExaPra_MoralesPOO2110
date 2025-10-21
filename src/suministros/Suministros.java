
package suministros;


public class Suministros {
    private String nombre;
    private int cantidad;

    public Suministros(String nombre, int cantidad) {
        this.nombre = nombre;
        this.cantidad = cantidad;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCantidad() {
        return cantidad;
    }
    
    
}
