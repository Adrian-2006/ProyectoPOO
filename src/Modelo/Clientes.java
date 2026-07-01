
package Modelo;
public class Clientes {
    private int id_cliente;
    private String dni;
    private String nombres;
    private String apellido;
    private String telefono;
    
    public Clientes(){
    }
    public void setId_cliente(int id_cliente){
        this.id_cliente=id_cliente;
    }
    public int getId_cliente(){
        return id_cliente;
    }
    public void setNombres(String nombres){
        this.nombres=nombres;
    }
    public String getNombres(){
        return nombres;
    }
    public void setApellidos(String apellido){
        this.apellido=apellido;
    }
    public String getApellido(){
        return apellido;
    }
    public void setTelefono(String telefono){
        this.telefono=telefono;
    }
    public String getTelefono(){
        return telefono;
    }
}
