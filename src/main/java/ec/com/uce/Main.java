package ec.com.uce;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import ec.com.uce.application.service.FacturaServiceCompletableFuture;
import ec.com.uce.application.service.ReporteService;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Reporte;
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
        private ReporteService reportService;

        @Override
        public int run(String... args) {
            List<Reporte> lsta = new ArrayList<>();

            for (int i = 0; i < 10; i++) {
                Reporte r = new Reporte();
                r.setTitulo("Reporte" + i);
                r.setDescripcion("Descripcion" + i);
                r.setFecha(LocalDateTime.now());

                lsta.add(r);

        
            }
            this.reportService.guardarListaReportes(lsta);
            return 0;
        }

    }
}