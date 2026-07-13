package ec.com.uce.application.service;

import java.time.LocalDateTime;

import ec.com.uce.domain.model.Auditoria;
import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Auditar
@Interceptor
@Priority(1)
public class AuditorInterceptor {

      @Inject
    private AuditorService auditorService;

    @AroundInvoke
    public Object ejecutar(InvocationContext context) throws Exception {

        String nombreMetodo = context.getMethod().getName();
        // String argumentos = Arrays.toString(context.getParameters());

        long inicio = System.currentTimeMillis();

        System.out.println("Iniciando método: " + nombreMetodo);
        // System.out.println("Argumentos: " + argumentos);

        Object resultado = context.proceed();

        long fin = System.currentTimeMillis();
        long tiempo = fin - inicio;

        System.out.println("Método: " + nombreMetodo);
        System.out.println("Tiempo de ejecución: " + tiempo + " ms");

        Auditoria auditoria = new Auditoria();
        auditoria.setNombreMetodo(nombreMetodo);
        // auditoria.setArgumentos(argumentos);
        auditoria.setFechaHoraEjecucion(LocalDateTime.now());
        auditoria.setTiempoEjecucionMs(tiempo);

        auditorService.guardar(auditoria);

        return resultado;
    }

    // cada vez que se guarde un estudiante se va a llamar un interceptor
    // archivo Inteceptor
}