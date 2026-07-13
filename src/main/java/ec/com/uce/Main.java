package ec.com.uce;

import java.util.ArrayList;
import java.util.List;

import ec.com.uce.application.service.ReporteService;
import ec.com.uce.application.service.VehiculoService;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.domain.model.Vehiculo;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String... args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private VehiculoService vehiculoService;

        @Override
        public int run(String... args) {

            System.out.println("Nombre del hilo MAIN: "
                    + Thread.currentThread().getName());

            System.out.println("ID: "
                    + Thread.currentThread().threadId());

            List<Vehiculo> listaVehiculos = new ArrayList<>();

            for (int i = 0; i < 500_000; i++) {

                Vehiculo vehiculo = new Vehiculo();

                vehiculo.setPlaca("ABC-" + i);
                vehiculo.setMarca("Marca " + i);
                vehiculo.setModelo("Modelo " + i);
                vehiculo.setAño(2020);
                vehiculo.setCilindros(4);

                listaVehiculos.add(vehiculo);
            }

            System.out.println(
                    "Cantidad de vehículos creados: "
                            + listaVehiculos.size());

            // PRUEBA SECUENCIAL
           /* this.vehiculoService
                    .guardarListaVehiculoSecuencial(listaVehiculos);*/

            // PRUEBA PARALELO
            this.vehiculoService
                    .guardarListaVehiculoParalelo(listaVehiculos);

            return 0;
        }
    }
}