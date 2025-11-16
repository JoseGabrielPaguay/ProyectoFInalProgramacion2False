package co.edu.uniquindio.proyectofinalp2.patterns.strategy;

import co.edu.uniquindio.proyectofinalp2.model.Envio;

/**
 * PATRÓN STRATEGY (RF-044.1)
 * Interface para diferentes algoritmos de cálculo de tarifas.
 */
public interface CalculoTarifaStrategy {
    double calcularTarifa(Envio envio);
}


