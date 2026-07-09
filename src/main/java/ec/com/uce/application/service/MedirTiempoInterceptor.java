package ec.com.uce.application.service;

import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@MedirTiempo // se pone la anotacion para que se ejecute el interceptor
@Interceptor
@Priority(1)
public class MedirTiempoInterceptor {

    @AroundInvoke
    public Object medir(InvocationContext context) throws Exception {
        System.out.println("Ejecutando interceptor para medir tiempo");
        System.out.println("Metodo interceptado: " + context.getMethod().getName()); 
        long inicio = System.currentTimeMillis();

        
        Object resultado = context.proceed();

        long fin = System.currentTimeMillis();

        long tiempoTranscurrido = fin - inicio;
        System.out.println("Tiempo transcurrido: " + tiempoTranscurrido + " ms");

        return resultado;
    }
}