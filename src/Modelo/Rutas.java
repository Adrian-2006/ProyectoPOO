
package Modelo;

public class Rutas {
    private int id_ruta;
    private String origen;
    private String destino;
    private double precio_base;
    
    public Rutas(){
    }
    
    public void setId_ruta(int id_ruta){
        this.id_ruta=id_ruta;
    }
    public int getId_ruta(){
        return id_ruta;
    }
    public void setOrigen(String origen){
        this.origen=origen;
    }
    public String getOrigen(){
        return origen;
    }
    public void setDestino(String destino){
        this.destino=destino;
    }
    public String getDestino(){
        return destino;
    }
    public void setPrecio_base(double precio_base){
        this.precio_base=precio_base;
    }
    public double getPrecio_base(){
        return precio_base;
    }
}
