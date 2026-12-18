package daw.parla.world.view;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

import daw.parla.world.model.Atraccion;

public class Menu implements GUI {
    private GUI vista;
    private Scanner sc = new Scanner(System.in);

    @Override
    public void mostrarAtracciones(List<Atraccion> atracciones) {
        for (Atraccion atraccion : atracciones) {
            System.out.println(atraccion);
        }
    }

    @Override
    public String[] pedirAtraccion() {
        String[] datosAtraccion = new String[7];

        datosAtraccion[0] = validarTipo("introduce el tipo de atraccion(mecanica/juego): ", "mecanica", "juego");

        escribirMsg("Introduce el nombre de la atracción: ");
        datosAtraccion[1] = sc.nextLine();

        datosAtraccion[2] = validarTipo("¿Está abierta?(si/no): ", "si", "no");

        datosAtraccion[3] = validarCategoria(
                "Introduce la categoría a la que pertenece(infantil/familiar/gran adrenalina)", "infantil", "familiar",
                "gran adrenalina");

        datosAtraccion[4] = validarInt("Introduce la cantidad máxima de participantes: ");
        if (datosAtraccion[0].equalsIgnoreCase("mecanica")) {
            
            datosAtraccion[5] = validarFormatoFecha("Introduce la ultima fecha de revisión de la atracción: ");

            String rusa = validarTipo("¿es una montaña rusa(si/no)", "si", "no");
            if (rusa.equalsIgnoreCase("si")) {                
                datosAtraccion[6] = validarInt("Introduce el número de loopings que tiene la montaña :");
            }
        } else {
            datosAtraccion[5] = validarDouble("Introduce el valor del premio: ");
        }
        return datosAtraccion;
    }

    //////////////////////////////////////
    // VALIDAR DATOS DE PEDIR ATRACCION////
    /////////////////////////////////////
    public String validarInt(String msg) {
        while (true) {
            try {
                escribirMsg(msg);
                String entrada = sc.nextLine().trim();
                Integer.parseInt(entrada);
                return entrada;
            } catch (Exception e) {
                escribirMsg("Error: Introduce un numero entero");
            }
        }
    }

    public String validarDouble(String msg) {
        while (true) {
            try {
                escribirMsg(msg);
                String entrada = sc.nextLine().trim();
                Double.parseDouble(entrada);
                return entrada;

            } catch (Exception e) {
                escribirMsg("Error: Introduce un numero entero o decimal:");
            }
        }
    }

    public String validarTipo(String msg, String tipo1, String tipo2) {// validamos el tipo para que el texto que
                                                                       // introduzcan siempre sea juego/mecanica
        while (true) {
            escribirMsg(msg);
            String entrada = sc.nextLine().trim();
            if (entrada.equalsIgnoreCase(tipo1) || entrada.equalsIgnoreCase(tipo2)) {
                return entrada;
            }
            escribirMsg("Error  en el tipo, por favor introduce " + tipo1 + " o " + tipo2);
        }
    }

    public String validarCategoria(String msg, String cat1, String cat2, String cat3) {

        while (true) {
            escribirMsg(msg);
            String entrada = sc.nextLine().trim();
            if (entrada.equalsIgnoreCase(cat1) || entrada.equalsIgnoreCase(cat2) || entrada.equalsIgnoreCase(cat3)) {
                return entrada.toUpperCase().replace(" ", "_");// remplazamos el espacio que mete el usuario por una guión bajo para que sea enum
            }
            escribirMsg("Error introduce una categoría correcta " + cat1 + ", " + cat2 + ", " + cat3);
        }
    }

    public String validarFormatoFecha(String msg){
        DateTimeFormatter formatFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");// creamos el patron de fecha
        while (true) {
            try {                
                escribirMsg(msg);
                String entrada = sc.nextLine().trim();//intentamos parsear el formato fecha, si el formato está mal salta al catch
                LocalDate.parse(entrada,formatFecha);
                return entrada;
            } catch (DateTimeParseException e) {// se captura la excepcion del formato de fecha
                escribirMsg("Error: el formato de fecha que has introducido es incorrecto, debes introducir(dd/MM/yyyy)");
            }
        }
    }

    // metodos sobrescritos de la interfaz con @Override
    @Override
    public void escribirMsg(String msg) {
        System.out.println(msg);
    }

    @Override
    public String pedirOpcion() {
        while (true) {
            String opcion;
            escribirMsg("Introduce una opcion de 1 a 4: "); 
            opcion =sc.nextLine().trim();
            if (opcion.matches("[1-4]")) {// regex sirve para rangos en String
                return opcion;
            }else{
                System.out.println("Error, introduce un numero entre 1 y 4 para continuar");
            }
            
        }
            
        
    }

    @Override
    public void mostrarMenu() {
        System.out.println("--- MENU ---");
        System.out.println("1.- Mostrar atracciones");
        System.out.println("2.-Agregar atraccion");
        System.out.println("3.- Generar informe");
        System.out.println("4.- salir");
    }

    @Override
    public String leerString(String msg) {
        System.out.println(msg);
        return sc.nextLine();
    }

    @Override
    public void salirMenu() {
        escribirMsg("Saliendo del programa");
    }
    @Override
    public void generarFicherocorrecto(){
        escribirMsg("Fichero generado correctamente");
    }

}
