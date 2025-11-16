package co.edu.uniquindio.proyectofinalp2.patterns.decorator;

import co.edu.uniquindio.proyectofinalp2.model.Envio;

/**
 * Decorator concreto para servicio de seguro
 */
public class DecoratorSeguro implements ServicioAdicionalDecorator {
    @Override
    public double calcularCostoAdicional(Envio envio) {
        return 5000; // Costo fijo del seguro
    }
}


