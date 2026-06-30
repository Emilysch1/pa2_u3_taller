package ec.com.uce;

import java.time.LocalDate;
import java.time.LocalDateTime;

import ec.com.uce.application.service.FacturaService;
import ec.com.uce.application.service.MailService;
import ec.com.uce.application.service.ReporteService;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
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
        private FacturaService facturaService;

        @Override
        public int run(String... args) {

            String nombreHilo = Thread.currentThread().getName();
            System.out.println("Nombre del hilo Main: " + nombreHilo);
            System.out.println("Id:" + Thread.currentThread().threadId());

            System.out.println("Iniciando Servicio de Factura");
            Factura fac = new Factura();
            fac.setFecha(LocalDate.of(2026, 10, 9));
            fac.setNumero("001-003");
            fac.setRuc("122254756");
            this.facturaService.guardar(fac);

            Factura fac2 = this.facturaService.buscarPorId(1);
            System.out.println(fac2.getNumero());
            System.out.println(fac2.getRuc());

            System.out.println("Fin del Servicio de Factura");

            return 0;
        }
    }
}
