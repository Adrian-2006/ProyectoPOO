
package Modelo;

public class Buses {
    private int id_bus;
    private String placa;
    private String marca;
    private String modelo;
    private String capacidad;
    private String estado;
    
    public Buses(){
    }
    public void setId_bus(int id_bus){
        this.id_bus=id_bus;
    }
    public int getId_bus(){
        return id_bus;
    }
    public void setMarca(String marca){
        this.marca=marca;
    }
    public String getMarca(){
        return marca;
    }
    public void setModelo(String modelo){
        this.modelo=modelo;
    }
    public String getModelo(){
        return modelo;
    }
    public void setCapacidad(String capacidad){
        this.capacidad=capacidad;
    }
    public String getCapacidad(){
        return capacidad;
    }
    public void setEstado(String estado){
        this.estado=estado;
    }
    public String getEstado(){
        return estado;
    }
}
