
package suministros;

import javax.swing.JOptionPane;


public class Suero extends Suministros{
    private String paciente;

    public Suero(String paciente, String nombre, int cantidad) {
        super(nombre, cantidad);
        this.paciente = paciente;
    }

    public String getPaciente() {
        return paciente;
    }

    public void setPaciente(String paciente) {
        this.paciente = paciente;
    }
    
 public void ImprimirDatossuero(){
     JOptionPane.showMessageDialog(null, "Estos son los Datos de los Sueros: \n"
                                                        +"\nPaciente: "+getPaciente()
                                                        +"\nNombre: "+getNombre()
                                                        +"\nCantidad: "+getCantidad());
 }
}
