package ec.com.uce.application.service;

import ec.com.uce.domain.model.Reporte;
import jakarta.enterprise.context.Dependent;

@Dependent
public class ReporteServiceTarea implements Runnable {

    private ReporteService reporteService;

    private Reporte reporte;

    public void setReporteService(ReporteService reporteService) {
        this.reporteService = reporteService;
    }

    public ReporteService getReporteService() {
        return reporteService;
    }

    public void setReporte(Reporte reporte) {
        this.reporte = reporte;
    }

    public Reporte getReporte() {
        return reporte;
    }

    /*
     * public ReporteServiceTarea(Reporte reporte, ReporteService reporteService) {
     * this.reporte = reporte;
     * this.reporteService = reporteService;
     * }
     */
    @Override
    public void run() {
        System.out.println("Nombre del Hilo: " + Thread.currentThread().getName());
        this.reporteService.guardar(this.reporte);
        System.out.println("Fin del hilo");
    }

}
