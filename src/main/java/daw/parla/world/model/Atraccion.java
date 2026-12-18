package daw.parla.world.model;

public abstract class Atraccion {
    private String nombre;
    private boolean abierta;
    private int capacidadMaxima;
    private Categoria categoria;

    public Atraccion(String nombre, boolean abierta, int capacidadMaxima, Categoria categoria) {
        this.nombre = nombre;
        this.abierta = abierta;
        this.capacidadMaxima = capacidadMaxima;
        this.categoria = categoria;
    }

    @Override
    public String toString() {                
        String estado = abierta ? "si" : "no";
        return "Atraccion nombre: " + nombre + ", abierta: " + estado + ", capacidadMaxima: " + capacidadMaxima
                + ", categoria; " + categoria ;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean isAbierta() {
        return abierta;
    }

    public void setAbierta(boolean abierta) {
        this.abierta = abierta;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public void setCapacidadMaxima(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

}
