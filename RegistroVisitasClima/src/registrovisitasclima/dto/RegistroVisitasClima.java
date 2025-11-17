/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package registrovisitasclima.dto;

import java.util.*;
import static registrovisitasclima.logica.Logica.calcularEstacion;
import static registrovisitasclima.logica.Logica.calcularTempPromedio;

/**
 *
 * @author silvi
 */
public class RegistroVisitasClima {

    private String ciudadVisitar;
    private Date fechaVisPre;
    private String calcularEstacion;
    private int tempMin;
    private int tempMax;
    private double calcularTempPromedio;

    public RegistroVisitasClima(String ciudadVisitar, Date fechaVisPre, String calcularEstacion, int tempMin, int tempMax, double calcularTempPromedio) {
        this.ciudadVisitar = ciudadVisitar;
        this.fechaVisPre = fechaVisPre;
        calcularEstacion();
        this.tempMin = tempMin;
        this.tempMax = tempMax;
        calcularTempPromedio();
    }

    public String getCiudadVisitar() {
        return ciudadVisitar;
    }

    public void setCiudadVisitar(String ciudadVisitar) {
        this.ciudadVisitar = ciudadVisitar;
    }

    public Date getFechaVisPre() {
        return fechaVisPre;
    }

    public void setFechaVisPre(Date fechaVisPre) {
        this.fechaVisPre = fechaVisPre;
    }

    public String getCalcularEstacion() {
        return calcularEstacion;
    }

    public void setCalcularEstacion(String calcularEstacion) {
        this.calcularEstacion = calcularEstacion;
    }

    public int getTempMin() {
        return tempMin;
    }

    public void setTempMin(int tempMin) {
        this.tempMin = tempMin;
    }

    public int getTempMax() {
        return tempMax;
    }

    public void setTempMax(int tempMax) {
        this.tempMax = tempMax;
    }

    public double getCalcularTempPromedio() {
        return calcularTempPromedio;
    }

    public void setCalcularTempPromedio(double calcularTempPromedio) {
        this.calcularTempPromedio = calcularTempPromedio;
    }

    
}
