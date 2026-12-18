package daw.parla.world.controller;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import javax.swing.text.DateFormatter;

import daw.parla.world.datosDAO.Dao;
import daw.parla.world.model.Atraccion;
import daw.parla.world.model.Categoria;
import daw.parla.world.model.Juego;
import daw.parla.world.model.Mecanica;
import daw.parla.world.model.MontaniaRusa;
import daw.parla.world.view.GUI;
import daw.parla.world.view.Menu;

public class Parque {
    
    List<Atraccion> atracciones = new ArrayList<>();
    GUI vista = new Menu();
    Dao dao = new Dao();

    public Parque() {
        registrarAtraccion(new Mecanica("la Noria", true, 20, Categoria.FAMILIAR, LocalDate.of(2026, 04, 1)));
        Juego j1 = new Juego("pescar patitos", true, 1, Categoria.INFANTIL, 1);
        atracciones.add(j1);
        atracciones.add(new MontaniaRusa("Black Mountain", false, 12, Categoria.GRAN_ADRENALINA,
                LocalDate.of(2026, 04, 15), 5));
    }

    public void iniciarApp() {
        vista = new Menu();
        String opcion = "";

        do {
            vista.mostrarMenu();
            opcion = vista.pedirOpcion();
            switch (opcion) {
                case "1":
                    vista.mostrarAtracciones(atracciones);
                    break;
                case "2":
                    agregarAtraccion();
                    break;
                case "3":
                dao.generarReporte(atracciones);
                    break;
                case "4":
                    vista.salirMenu();
                    break;

            }

        } while (!opcion.equals("4"));
    }

    

    public void agregarAtraccion() { // agregaraatraccion manualmente pidiendo al usuario los datos desde la vista
        String[] datos = vista.pedirAtraccion();
        String tipo = datos[0];
        String nombre = datos[1];
        boolean esMecanica = datos[2].equalsIgnoreCase("si");

        String categoriaTexto = datos[3];
        Categoria categoriaEnum = Categoria.valueOf(categoriaTexto);
        int maxParticipantes = Integer.parseInt(datos[4]);
        String fechaRev = datos[5];

        // separamos por tipo de atraccion para instanciar el objeto
        // correcto(mecanica/juego)
        if (tipo.equalsIgnoreCase("mecanica")) {
            LocalDate fechaFormat = LocalDate.parse(fechaRev, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            Mecanica mecanica = new Mecanica(nombre, esMecanica, maxParticipantes, categoriaEnum, fechaFormat);
            registrarAtraccion(mecanica);
            if (datos[6] != null) {
                int loopings = Integer.parseInt(datos[6]);
                MontaniaRusa rusa = new MontaniaRusa(nombre, esMecanica, maxParticipantes, categoriaEnum, fechaFormat,
                        loopings);
                registrarAtraccion(rusa);
            }
        } else if (tipo.equalsIgnoreCase("juego")) {
            double valorPremio = Double.parseDouble(datos[5]);
            Juego juego = new Juego(nombre, esMecanica, maxParticipantes, categoriaEnum, valorPremio);
            registrarAtraccion(juego);
        }

    }

    public void registrarAtraccion(Atraccion a) {// registra los metodos desde el constructor directamente a la lista
        atracciones.add(a);
    }
}