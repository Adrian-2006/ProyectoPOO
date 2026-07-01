
package Modelo;

public class Choferes {
    private int id_chofer;
    private String dni;
    private String nombres;
    private String apellidos;
    private String licencia;
    private String telefono;
    private String estado;
    
    public Choferes(){
    }
    public void setId_chofer(int id_chofer){
        this.id_chofer=id_chofer;
    }
    public int getId_chofer(){
        return id_chofer;
    }
    public void setDni(String dni){
        this.dni=dni;
    }
    public String getDni(){
        return dni;
    }
    public void setApellidos(String apellidos){
        this.apellidos=apellidos;
    }
    public String getApellidos(){
        return apellidos;
    }
    public void setLicencia(String licencia){
        this.licencia=licencia;
    }
    public String getLicencia(){
        return licencia;
    }
    public void setTelefono(String telefono){
        this.telefono=telefono;
    }
    public String getTelefono(){
        return telefono;
    }
    public void setEstado(String estado){
        this.estado=estado;
    }
    public String getEstado(){
        return estado;
    }
}
