package ec.com.uce.application.service;

import java.util.List;

import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infraestructure.repository.ReporteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ReporteService {

      @Inject
    private ReporteRepositoryImpl reporteRepositoryImpl;

    public void guardar(Reporte reporte) {

        String nombreHilo = Thread.currentThread().getName();

        System.out.println("Nombre del hilo ReporteService: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());

        this.reporteRepositoryImpl.persist(reporte);
    }

    @Auditar
    public void guardarListaReporte(List<Reporte> lista) {

        System.out.println("Cantidad recibida en el servicio: " + lista.size());

        for (Reporte reporte : lista) {
            this.guardar(reporte);
        }
    }

    @Auditar
    public void guardarListaReporteParalelo(List<Reporte> lista) {

        System.out.println("Cantidad recibida en paralelo: " + lista.size());

        lista.parallelStream().forEach(reporte -> {

            System.out.println(
                    "Procesando en el hilo: "
                            + Thread.currentThread().getName());

            this.guardar(reporte);
        });
    }

    public Reporte buscarPorId(Integer id) {
        return this.reporteRepositoryImpl.findById(id);
    }
}