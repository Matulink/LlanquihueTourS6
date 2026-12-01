package data;
//Crea instancias de prueba de cada subclase.
import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;

public class GestorServicios {

    public static void mostrarServiciosDePrueba() {
        RutaGastronomica ruta1 = new RutaGastronomica("Ruta del Salmón", 4, 5);
        RutaGastronomica ruta2 = new RutaGastronomica("Sabores de Frutillar", 3, 4);

        PaseoLacustre paseo1 = new PaseoLacustre("Paseo Lago Llanquihue", 2, "Catamarán");
        PaseoLacustre paseo2 = new PaseoLacustre("Navegación Río Maullín", 3, "Lancha");

        ExcursionCultural excursion1 = new ExcursionCultural(
                "Ruta de los Colonos", 5, "Museo Colonial Alemán"
        );
        ExcursionCultural excursion2 = new ExcursionCultural(
                "Historia de Puerto Varas", 2, "Iglesia Sagrado Corazón"
        );

        System.out.println("=== Servicios turísticos Llanquihue Tour ===");
        System.out.println(ruta1);
        System.out.println(ruta2);
        System.out.println(paseo1);
        System.out.println(paseo2);
        System.out.println(excursion1);
        System.out.println(excursion2);
    }
}