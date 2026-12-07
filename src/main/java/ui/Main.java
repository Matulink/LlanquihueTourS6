package ui;
//Ejecuta el programa y muestra los servicios por consola.
import java.util.List;

import data.GestorServicios;
import model.ServicioTuristico;

public class Main {
    public static void main(String[] args) {
        List<ServicioTuristico> servicios = GestorServicios.obtenerServiciosDePrueba();

        System.out.println("=== Servicios turísticos Llanquihue Tour ===");

        for (ServicioTuristico servicio : servicios) {
            System.out.println(servicio.mostrarInformacion());
        }
    }
}