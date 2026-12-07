package data;

import java.util.ArrayList;
import java.util.List;
//Crea instancias de prueba de cada subclase.
import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;
import model.ServicioTuristico;

public class GestorServicios {
    public static List<ServicioTuristico> obtenerServiciosDePrueba() {
        List<ServicioTuristico> servicios = new ArrayList<>();

        servicios.add(new RutaGastronomica("Ruta del Salmón", 4, 5));
        servicios.add(new RutaGastronomica("Sabores de Frutillar", 3, 4));
        servicios.add(new PaseoLacustre("Paseo Lago Llanquihue", 2, "Catamarán"));
        servicios.add(new PaseoLacustre("Navegación Río Maullín", 3, "Lancha"));
        servicios.add(new ExcursionCultural("Ruta de los Colonos", 5, "Museo Colonial Alemán"));
        servicios.add(new ExcursionCultural("Historia de Puerto Varas", 2, "Iglesia Sagrado Corazón"));

        return servicios;
    }

    public static void mostrarServiciosDePrueba() {
        List<ServicioTuristico> servicios = obtenerServiciosDePrueba();

        System.out.println("=== Servicios turísticos Llanquihue Tour ===");

        for (ServicioTuristico servicio : servicios) {
            System.out.println(servicio.mostrarInformacion());
        }
    }
}