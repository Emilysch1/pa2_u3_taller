package ec.com.uce.application.service;

import jakarta.annotation.Priority;
import jakarta.interceptor.Interceptor;

import jakarta.interceptor.AroundInvoke;

import jakarta.interceptor.InvocationContext;

@MedirTiempo // Vincula esta clase con la anotación de arriba
@Interceptor
@Priority(1)
public class MedirTiempoInterceptor {

    @AroundInvoke
    public Object calcularTiempo(InvocationContext context) throws Exception {
        String nombreMethod = context.getMethod().getName();
        long inicio = System.currentTimeMillis();
        System.out.println("Inicio del " + nombreMethod);

        try {
            Object resultado = context.proceed();
            return resultado;
        } finally {

            long fin = System.currentTimeMillis();
            System.out.println("Fin del " + nombreMethod);
            System.out.println("Tiempo: " + (fin - inicio) + " ms");
        }
    }
}