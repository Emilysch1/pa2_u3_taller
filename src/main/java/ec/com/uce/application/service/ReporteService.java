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

    @MedirTiempo
    public void guardar(Reporte reporte) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del ReporteService: " + nombreHilo);
        System.out.println("Id:" + Thread.currentThread().threadId());
        try{
            Thread.sleep(3000);
            this.reporteRepositoryImpl.persist(reporte);
        }catch(Exception e){
            System.err.println("Error al guardar reporte: " + e.getMessage());
        }
    }

    @MedirTiempo
    public void guardarListaReportes(List<Reporte> lista) {
        for(Reporte r : lista) {
            this.guardar(r);
        }
    }
    public Reporte buscarPorId(Integer id) {
        // return Reporte.findById(id);
        return this.reporteRepositoryImpl.findById(id);
    }

}
