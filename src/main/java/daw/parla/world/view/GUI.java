package daw.parla.world.view;

import java.util.List;

import daw.parla.world.model.Atraccion;

public interface GUI {
    
    public void mostrarMenu();

    public String leerString(String msg);

    public String pedirOpcion();

    public void mostrarAtracciones(List<Atraccion> lista);
    
    public String[] pedirAtraccion();

    public void salirMenu();

    public void escribirMsg(String msg);

    public void generarFicherocorrecto();


    
}
