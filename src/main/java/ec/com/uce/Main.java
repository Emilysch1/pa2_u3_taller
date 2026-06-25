package ec.com.uce;


import java.time.LocalDate;

import ec.com.uce.application.service.FacturaService;
import ec.com.uce.domain.model.Factura;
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
        public int run(String... args) throws Exception {

            System.out.println("prueba de nuevo proyacto");
            Factura  fac = new Factura();
            fac.setFecha(LocalDate.of(2026, 10, 9));
            fac.setNumero("001-003");
            fac.setRuc("122254756");
            this.facturaService.guardar(fac);

            
            return 0;
        }
    }

}
