package daw.parla.world.model;

public class Juego extends Atraccion {
    private double valorPremio;

    public Juego(String nombre, boolean abierta, int capacidadMaxima, Categoria categoria, double valorPremio) {
        super(nombre, abierta, capacidadMaxima, categoria);
        this.valorPremio = valorPremio;
    }

    @Override
    public String toString() {
        return "- Juego - " + super.toString() + " valorPremio: " + valorPremio;
    }

    public double getValorPremio() {
        return valorPremio;
    }

    public void setValorPremio(double valorPremio) {
        this.valorPremio = valorPremio;
    }

}
