package ec.com.uce.application.service;

import java.time.LocalDateTime;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infraestructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class FacturaServiceParalelo {

    @Inject
    private FacturaRepositoryImpl facturaRepositoryImpl;
    @Inject
    private ReporteServiceTarea reporteServiceTarea;
    @Inject
    private MailServiceTarea mailServiceTarea;

    @MedirTiempo
    public void guardar(Factura factura) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del FacturaServiceParalelo: " + nombreHilo);
        System.out.println("Id:" + Thread.currentThread().threadId());
        this.facturaRepositoryImpl.persist(factura);

        ExecutorService executorService = Executors.newFixedThreadPool(2);
        Reporte repo = new Reporte();
        repo.setDescripcion("Descripcion");
        repo.setAutor("Emily Chango Q");
        repo.setTitulo("Extraño a mi ex");
        repo.setFecha(LocalDateTime.now());
        this.reporteServiceTarea.setReporte(repo);
        // ReporteServiceTarea reporteTarea = new ReporteServiceTarea(repo,
        // reporteService);
        Future<?> reporteFuture = executorService.submit(reporteServiceTarea);

        Mail mail = new Mail();
        mail.setAsunto("Imprtamre");
        mail.setMensaje("Se a enviado el Mensaje");
        mail.setDestinatario("Emily");
        mail.setRemitente("Manuel Q");
        this.mailServiceTarea.setMail(mail);
        // MailServiceTarea mailTarea = new MailServiceTarea(mail, mailService);
        Future<?> mailFuture = executorService.submit(mailServiceTarea);
        try {
            reporteFuture.get(); // .get es que tiene terminarse la tarea de reporte
            mailFuture.get();
        } catch (Exception e) {
            // Cerrar el proceso de ejecución, indicando que ya no se enviarán más tareas
        }
        executorService.shutdown();
    }
}
