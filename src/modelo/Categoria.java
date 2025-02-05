package modelo;

public class Categoria {
    //Atributos
    private int idCategoria;
    private String descripcion;
    private int estado;
    
    //Constructor
    public Categoria(){
        this.idCategoria = 0;
        this.descripcion = "";
        this.estado = 0;
    }
    
    //Constructor Sobrecargado
    public Categoria(int idCategoria, String descripcion, int estado) {
        this.idCategoria = idCategoria;
        this.descripcion = descripcion;
        this.estado = estado;
    }

    //Metodos Get y Set
    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }
}
