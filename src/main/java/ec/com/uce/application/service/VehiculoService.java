package ec.com.uce.application.service;

import java.util.List;

import ec.com.uce.domain.model.Vehiculo;
import ec.com.uce.infraestructure.repository.VehiculoRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class VehiculoService {

    @Inject
    private VehiculoRepositoryImpl vehiculoRepository;

    public void guardar(Vehiculo vehiculo) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Guardando en BD - Hilo: " + nombreHilo + " | Id: " + Thread.currentThread().threadId());
        try {
            this.vehiculoRepository.persist(vehiculo);
        } catch(Exception e) {
            System.err.println("Error al guardar: " + e.getMessage());
        }
    }

    @Auditar
    public void guardarListaVehiculo(List<Vehiculo> lista) {
        System.out.println("=== INICIANDO PROCESAMIENTO PARALELO (SIMULACIÓN DE ESPERA) ===");

      
        lista.parallelStream().forEach(v -> {
            String nombreHiloParalelo = Thread.currentThread().getName();
            System.out.println("Retraso simulado en hilo: " + nombreHiloParalelo);
            try {
                Thread.sleep(3); 
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        System.out.println("=== ASENTANDO REGISTROS EN POSTGRESQL ===");
        
        for(Vehiculo v : lista) {
            this.guardar(v);
        }
    }

    public Vehiculo buscarPorId(Integer id) {
        return this.vehiculoRepository.findById(id);
    }
}