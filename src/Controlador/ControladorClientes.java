
package Controlador;
import java.awt.event.ActionListener;
import Vista.*;
import Modelo.*;
import Procesos.*;
import java.awt.event.ActionEvent;
import javax.swing.table.DefaultTableModel;
public class ControladorClientes implements ActionListener{
    frmMenuBuss Vista;
    Clientes cli;
    DefaultTableModel mt;
    public ControladorClientes(frmMenuBuss Vista){
        this.Vista=Vista;
        Vista.btnNuevo.addActionListener(this);
        Vista.btnRegistrar.addActionListener(this);
        mt=ProcesosCliente.FormatoTabla(Vista);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
         if(e.getSource()==Vista.btnRegistrar){
            mt=ProcesosCliente.FormatoTabla(Vista);
        }
        if(e.getSource()==Vista.btnNuevo){
            ProcesosEstudiante.LimpiarEntradas(Vista);
        }
    }
    }
    
    
}
