package ec.com.uce.application.service;

import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

import jakarta.interceptor.InterceptorBinding;

@InterceptorBinding // ¡Esta anotación es clave en Jakarta!
@Inherited
@Target({ METHOD, TYPE })
@Retention(RUNTIME)
public @interface MedirTiempo {
    
}