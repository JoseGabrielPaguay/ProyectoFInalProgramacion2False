package co.edu.uniquindio.proyectofinalp2.patterns.decorator;

import co.edu.uniquindio.proyectofinalp2.model.Envio;

/**
 * PATRÓN DECORATOR (RF-043.2)
 * Permite añadir responsabilidades dinámicamente a los objetos Envío.
 * No altera su estructura base.
 */
public interface ServicioAdicionalDecorator {
    double calcularCostoAdicional(Envio envio);
}

