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
        this.vehiculoRepository.persist(vehiculo);
    }

    @Auditar
    public void guardarListaVehiculoSecuencial(List<Vehiculo> lista) {

        System.out.println("=== PROCESAMIENTO SECUENCIAL ===");
        System.out.println("Cantidad de vehículos: " + lista.size());

        lista.stream().forEach(vehiculo -> {
            this.guardar(vehiculo);
        });
    }

    @Auditar
    public void guardarListaVehiculoParalelo(List<Vehiculo> lista) {

        System.out.println("=== PROCESAMIENTO PARALELO FORK-JOIN ===");
        System.out.println("Cantidad de vehículos: " + lista.size());

        lista.parallelStream().forEach(vehiculo -> {
            this.guardar(vehiculo);
        });
    }

    public Vehiculo buscarPorId(Integer id) {
        return this.vehiculoRepository.findById(id);
    }
}