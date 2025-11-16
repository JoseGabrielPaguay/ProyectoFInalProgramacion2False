package co.edu.uniquindio.proyectofinalp2.patterns.decorator;

import co.edu.uniquindio.proyectofinalp2.model.Envio;

/**
 * Decorator concreto para servicio prioritario
 */
public class DecoratorPrioritario implements ServicioAdicionalDecorator {
    @Override
    public double calcularCostoAdicional(Envio envio) {
        return 10000; // Costo fijo de entrega prioritaria
    }
}


