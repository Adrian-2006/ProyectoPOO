
package Controlador;
import java.awt.event.ActionListener;
import java.awt.ActiveEvent;
import Vista.*;

import Factory.VistaFactory;
import Procesos.*;
import java.awt.event.ActionEvent;
public class ControladorMenu implements ActionListener{
    frmMenuBuss Vista;
    
    public ControladorMenu(){
        this.Vista=Vista;
        Vista.itemBuses.addActionListener(this);
        Vista.itemChoferes.addActionListener(this);
        Vista.itemCliente.addActionListener(this);
        Vista.itemRuta.addActionListener(this);
        Vista.itemVentas.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==Vista.itemCliente){
            VistaFactory.CrearVista("Cliente","Registro de Cliente",Vista.spnDesktop);
        }
    }
    
}
