package daw.parla.world.model;

import java.time.LocalDate;

public class MontaniaRusa extends Mecanica{
    private int loopings;

    public MontaniaRusa(String nombre, boolean abierta, int capacidadMaxima, Categoria categoria,
            LocalDate fechaUltimaRevision, int loopings) {
        super(nombre, abierta, capacidadMaxima, categoria, fechaUltimaRevision);
        this.loopings = loopings;
    }

    @Override
    public String toString() {
        return "-MontaniaRusa - " + super.toString() +  " loopings: " + loopings ;
    }

    public int getLoopings() {
        return loopings;
    }

    public void setLoopings(int loopings) {
        this.loopings = loopings;
    }
    
    
}
