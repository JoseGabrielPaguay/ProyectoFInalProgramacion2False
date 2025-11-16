package co.edu.uniquindio.proyectofinalp2.patterns.strategy;

import co.edu.uniquindio.proyectofinalp2.model.Envio;
import co.edu.uniquindio.proyectofinalp2.model.ServicioAdicional;

/**
 * Estrategia concreta: cálculo de tarifa prioritaria
 */
public class CalculoTarifaPrioritaria implements CalculoTarifaStrategy {
    private final CalculoTarifaEstandar calculoEstandar;
    
    public CalculoTarifaPrioritaria() {
        this.calculoEstandar = new CalculoTarifaEstandar();
    }
    
    @Override
    public double calcularTarifa(Envio envio) {
        double costoBase = calculoEstandar.calcularTarifa(envio);
        
        // Agregar recargo por prioridad
        if (envio.getServiciosAdicionales().contains(ServicioAdicional.ENTREGA_PRIORITARIA)) {
            costoBase = costoBase * 1.5; // 50% adicional
        }
        
        return costoBase;
    }
}


