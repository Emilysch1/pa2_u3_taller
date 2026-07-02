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
    private ReporteService reporteService;
    @Inject
    private MailService mailService;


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
        ReporteServiceTarea reporteTarea = new ReporteServiceTarea(repo, reporteService);
        Future<?> reporteFuture = executorService.submit(reporteTarea);

        Mail mail = new Mail();
        mail.setAsunto("Imprtamre");
        mail.setMensaje("Se a enviado el Mensaje");
        mail.setDestinatario("Emily");
        mail.setRemitente("Manuel Q");
        MailServiceTarea mailTarea = new MailServiceTarea(mail, mailService);
        Future<?> mailFuture = executorService.submit(mailTarea);

        // Cerrar el proceso de ejecución, indicando que ya no se enviarán más tareas

        executorService.shutdown();
    }
}