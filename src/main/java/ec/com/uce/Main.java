package ec.com.uce;

import java.util.ArrayList;
import java.util.List;

import ec.com.uce.application.service.ReporteService;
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
        private ReporteService reporteService;

        @Override
        public int run(String... args) {

            String nombreHilo = Thread.currentThread().getName();

            System.out.println("Nombre del hilo MAIN: " + nombreHilo);
            System.out.println("ID: " + Thread.currentThread().threadId());

            List<Reporte> lista = new ArrayList<>();

            for (int i = 0; i < 1000; i++) {

                Reporte reporte = new Reporte();

                reporte.setTitulo("Título " + i);
                reporte.setDescripcion("Descripción " + i);
                reporte.setAutor("Autor " + i);

                lista.add(reporte);
            }

            System.out.println("Cantidad de reportes: " + lista.size());

            this.reporteService.guardarListaReporteParalelo(lista);

            return 0;
        }
    }
}