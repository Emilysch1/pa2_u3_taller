package ec.com.uce.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "vehiculo")
public class Vehiculo {

    @Id
    @SequenceGenerator(name = "seq_vehiculo_generador", sequenceName = "seq_vehiculo", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_vehiculo_generador")
    @Column(name = "vehi_id")
    public Integer id;
    @Column(name = "vehi_placa")
    public String placa;
    @Column(name = "vehi_marca")
    public String marca;
    @Column(name = "vehi_modelo")
    public String modelo;
    @Column(name = "vehi_año")
    public Integer año;
    @Column(name = "vehi_cilindros")
    public Integer cilindros;


    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getPlaca() {
        return placa;
    }
    public void setPlaca(String placa) {
        this.placa = placa;
    }
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public Integer getAño() {
        return año;
    }
    public void setAño(Integer año) {
        this.año = año;
    }
    public Integer getCilindros() {
        return cilindros;
    }
    public void setCilindros(Integer cilindros) {
        this.cilindros = cilindros;
    }

    @Override
public String toString() {
    return "Vehiculo{" +
           "placa='" + placa + '\'' +
           ", marca='" + marca + '\'' +
           ", modelo='" + modelo + '\'' +
           ", año=" + año +
           ", cilindros=" + cilindros +
           '}';
}
    
}
