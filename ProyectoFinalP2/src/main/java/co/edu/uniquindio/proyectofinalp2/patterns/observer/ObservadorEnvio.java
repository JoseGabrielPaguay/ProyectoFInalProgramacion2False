package co.edu.uniquindio.proyectofinalp2.patterns.observer;

import co.edu.uniquindio.proyectofinalp2.model.EstadoEnvio;

/**
 * PATRÓN OBSERVER (RF-044.2)
 * Interface para objetos que observan cambios en el estado de envíos.
 */
public interface ObservadorEnvio {
    void actualizar(String idEnvio, EstadoEnvio nuevoEstado);
}


