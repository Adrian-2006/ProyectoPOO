
package Factory;
import javax.swing.JDesktopPane;
import javax.swing.JInternalFrame;
import Vista.*;
import Controlador.*; 
public class VistaFactory {
    public static void PresentarVista(JInternalFrame iframe,JDesktopPane Contenedor){
        Contenedor.removeAll();
        Contenedor.add(iframe);
        Contenedor.repaint();
        int x =(Contenedor.getWidth()-iframe.getWidth())/2;
         int y =(Contenedor.getHeight()-iframe.getHeight())/2;
         iframe.setLocation(x, y); //encuentro del punto medio
         iframe.setVisible(true); //para que se haga visible
    }
    public static void CrearVista(String nomvista, String titulo,JDesktopPane Contenedor){
    if(nomvista.equals("Clientes")){
            frmMenuBuss mb=new frmMenuBuss();
            ControladorClientes cc =new ControladorClientes(mb);
            mb.setTitle(titulo);
            PresentarVista(mb,Contenedor);
    }
    }
}
