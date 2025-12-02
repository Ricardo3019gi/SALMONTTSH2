package cl.duoc.salmonttsh.data;

import model.CentroCultivo;
import model.PlantaProceso;
import model.UnidadOperativa;

public class GestorUnidades {

    public UnidadOperativa[] crearUnidadesEjemplo() {

        UnidadOperativa[] unidades = new UnidadOperativa[4];

        // Dos centros de cultivo
        unidades[0] = new CentroCultivo("Centro Cochamó", "Cochamó", 1200.5);
        unidades[1] = new CentroCultivo("Centro Hornopirén", "Hornopirén", 950.8);

        // Dos plantas de proceso
        unidades[2] = new PlantaProceso("Planta Quellón", "Quellón", 300);
        unidades[3] = new PlantaProceso("Planta Calbuco", "Calbuco", 450);

        return unidades;
    }
}
