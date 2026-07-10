package ec.com.uce;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import ec.com.uce.application.service.FacturaServiceCompletableFuture;
import ec.com.uce.application.service.ReporteService;
import ec.com.uce.application.service.VehiculoService;
import ec.com.uce.domain.model.Factura;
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
            System.out.println("=== INICIANDO CARGA MASIVA DE VEHÍCULOS ===");
            
            List<Vehiculo> listaVehiculos = new ArrayList<>();

    
            for (int i = 1; i <= 500; i++) {
                Vehiculo v = new Vehiculo();
                v.setPlaca("ABC-" + (1000 + i));
                v.setMarca("Marca " + i);
                v.setModelo("Modelo " + i);
                v.setAño(2020 + (i % 6));
                v.setCilindros(1600 + (i % 3) * 400);

                listaVehiculos.add(v);
            }

            
            this.vehiculoService.guardarListaVehiculo(listaVehiculos);
            
            System.out.println("=== PROCESO DE VEHÍCULOS FINALIZADO ===");
            return 0;
        }
    }
}
    