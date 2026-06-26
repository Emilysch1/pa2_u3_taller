package ec.com.uce;

import java.time.LocalDateTime;

import ec.com.uce.application.service.MailService;
import ec.com.uce.application.service.ReporteService;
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
        private MailService mailService;
        @Inject
        private ReporteService reporteService;

        @Override
        public int run(String... args) {

            System.out.println("Prueba Mail y Reporte");

            // ===== MAIL =====
            Mail mail = new Mail();
            mail.setRemitente("emily@gmail.com");
            mail.setDestinatario("juan@gmail.com");
            mail.setAsunto("Reunión");
            mail.setMensaje("Nos vemos mañana");
            mail.setFecha(LocalDateTime.now());


            this.mailService.guardar(mail);

            Mail mailBuscado = mailService.buscarPorId(mail.getId());
            System.out.println("Asunto del Mail: " + mailBuscado.getAsunto());

            // ===== REPORTE =====
            Reporte reporte = new Reporte();
            reporte.setTitulo("Reporte de Ventas");
            reporte.setDescripcion("Ventas del mes de junio");
            reporte.setAutor("Emily Chango");
            reporte.setFecha(LocalDateTime.now());
            reporte.setEstado("Generado");

            this.reporteService.guardar(reporte);

            Reporte reporteBuscado = reporteService.buscarPorId(reporte.getId());
            System.out.println("Título del Reporte: " + reporteBuscado.getTitulo());

            return 0;
        }
    }
}
