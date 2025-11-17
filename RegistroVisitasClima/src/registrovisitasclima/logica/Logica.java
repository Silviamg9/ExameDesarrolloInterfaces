/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package registrovisitasclima.logica;

import java.util.*;
import registrovisitasclima.dto.RegistroVisitasClima;

/**
 *
 * @author silvi
 */
public class Logica {
    
    private static final List<RegistroVisitasClima> ListaRegistroVisitasClima = new ArrayList<>();
    
    public static void añadirRegistro(RegistroVisitasClima registros){
        ListaRegistroVisitasClima.add(registros);
    }

    public static List<RegistroVisitasClima> getRegistroVisitasClima(){
        return new ArrayList<>(ListaRegistroVisitasClima);
    }
    
    public static void calcularEstacion(){
        
        
        
    }
    
    public static void calcularTempPromedio(){
        
    }
}
