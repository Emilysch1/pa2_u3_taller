package ec.com.uce.application.service;

import java.time.LocalDateTime;
import java.util.concurrent.CompletableFuture;

import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infraestructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class FacturaServiceCompletableFuture {

    @Inject
    private FacturaRepositoryImpl facturaRepositoryImpl;

    @Inject
    private ReporteService reporteService;

    @Inject
    private MailService mailService;

    @MedirTiempo
    public void guardar(Factura factura) {

        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del FacturaService: " + nombreHilo);
        System.out.println("Id:" + Thread.currentThread().threadId());
        this.facturaRepositoryImpl.persist(factura);

        Reporte repo = new Reporte();
        repo.setDescripcion("Descripcion");
        repo.setAutor("Emily Chango");
        repo.setTitulo("Reposrte del mes ");
        repo.setFecha(LocalDateTime.now());
        CompletableFuture<Void> completableReporte = CompletableFuture.runAsync(() -> 
        this.reporteService.guardar(repo)); //esta tarea ejecutale de manera paralela(asinccrona)

        Mail mail = new Mail();
        mail.setAsunto("Imprtamre");
        mail.setMensaje("Se a enviado el Mensaje");
        mail.setDestinatario("Emily");
        mail.setRemitente("Manuel");
        CompletableFuture<Void> completableMail = CompletableFuture.runAsync(() ->
        this.mailService.guardar(mail));// va ejecutar el codigo pero no va a terminar a ejecutar
       //Hasta que las 2 tareas se terminen
        CompletableFuture.allOf(completableReporte, completableMail).join();
    }
}