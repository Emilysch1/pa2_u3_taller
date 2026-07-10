package ec.com.uce.application.service;

import java.time.LocalDateTime;
import java.util.Arrays;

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
    private AuditorService auditoriaService;

    @AroundInvoke
    public Object medirTiempo(InvocationContext context) throws Exception {
        long inicio = System.currentTimeMillis();

        Object resultado = null;
        try {
            resultado = context.proceed();
        } finally {
            long fin = System.currentTimeMillis();
            long tiempoTotal = fin - inicio;

            String nombreMetodo = context.getMethod().getName();
            String argumentos = Arrays.toString(context.getParameters());

           
            if (argumentos.length() > 255) {
                argumentos = argumentos.substring(0, 250) + "...";
            }

            System.out.println(" Método ejecutado: " + nombreMetodo);
            System.out.println("Tiempo de ejecución: " + tiempoTotal + " ms\n");

         
            Auditoria auditoria = new Auditoria();
            auditoria.setNombreMetodo(nombreMetodo);
            auditoria.setArgumentos(argumentos);
            auditoria.setFechaHoraEjecucion(LocalDateTime.now());
            auditoria.setTiempoEjecucionMs(tiempoTotal);

            this.auditoriaService.guardar(auditoria);
        }

        return resultado;
    }
}