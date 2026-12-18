package daw.parla.world.model;

import java.time.LocalDate;

public class Mecanica extends Atraccion{
    private LocalDate fechaUltimaRevision;

    public Mecanica(String nombre, boolean abierta, int capacidadMaxima, Categoria categoria,
            LocalDate fechaUltimaRevision) {
        super(nombre, abierta, capacidadMaxima, categoria);
        this.fechaUltimaRevision = fechaUltimaRevision;
    }

    @Override
    public String toString() {
        return "- Mecanica - " + super.toString() + " fechaUltimaRevision: " + fechaUltimaRevision;
    }

    public LocalDate getFechaUltimaRevision() {
        return fechaUltimaRevision;
    }

    public void setFechaUltimaRevision(LocalDate fechaUltimaRevision) {
        this.fechaUltimaRevision = fechaUltimaRevision;
    }
    
    
}
