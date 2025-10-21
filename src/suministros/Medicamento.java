
package suministros;

import javax.swing.JOptionPane;


public class Medicamento extends Suministros{
    private String medico;

    public Medicamento(String medico, String nombre, int cantidad) {
        super(nombre, cantidad);
        this.medico = medico;
    }

    public String getMedico() {
        return medico;
    }

    public void setMedico(String medico) {
        this.medico = medico;
    }
    
    public void ImprimirDatosmedicamento(){
        JOptionPane.showMessageDialog(null, "Estos son los datos de los Medicamentos: \n"
                                                +"\nMedico: "+getMedico()
                                                +"\nNombre: "+getNombre()
                                                +"\nCantidad: "+getCantidad());
    }
}
