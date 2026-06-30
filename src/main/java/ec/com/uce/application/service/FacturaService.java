package ec.com.uce.application.service;

import java.time.LocalDateTime;

import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infraestructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class FacturaService {

    @Inject
    private FacturaRepositoryImpl facturaRepositoryImpl;

    @Inject
    private ReporteService reporteService;

    @Inject
    private MailService mailService;

    @MedirTiempo
    public void guardar(Factura factura) {
        this.facturaRepositoryImpl.persist(factura);
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del FacturaService: " + nombreHilo);
        System.out.println("Id:" + Thread.currentThread().threadId());

        Reporte repo = new Reporte();
        repo.setDescripcion("Descripcion");
        repo.setAutor("Emily Chango");
        repo.setTitulo("Reposrte de la Factura");
        repo.setFecha(LocalDateTime.now());
        this.reporteService.guardar(repo);

        Mail mail = new Mail();
        mail.setAsunto("Imprtamre");
        mail.setMensaje("Se a enviado el Mensaje");
        mail.setDestinatario("Emily");
        mail.setRemitente("Manuel");
        this.mailService.guardar(mail);
    }

    public Factura buscarPorId(Integer id) {
        return this.facturaRepositoryImpl.findById(id);

    }

}
