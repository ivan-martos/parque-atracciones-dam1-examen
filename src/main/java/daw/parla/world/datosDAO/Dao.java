package daw.parla.world.datosDAO;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.List;

import daw.parla.world.model.Atraccion;

public class Dao {
public static final String FICHERO = "informe_parque.txt";

    public void generarReporte(List<Atraccion> atracciones) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FICHERO, true))) {
            bw.write("# ATRACCIONES");
            bw.newLine();
            for (Atraccion atraccion : atracciones) {
                bw.write(atraccion.toString());
                bw.newLine();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}
