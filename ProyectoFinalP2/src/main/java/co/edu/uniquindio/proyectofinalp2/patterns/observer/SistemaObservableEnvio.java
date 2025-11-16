package co.edu.uniquindio.proyectofinalp2.patterns.observer;

import co.edu.uniquindio.proyectofinalp2.model.EstadoEnvio;

import java.util.ArrayList;
import java.util.List;

/**
 * Sujeto observable: mantiene lista de observadores y notifica cambios
 */
public class SistemaObservableEnvio {
    private List<ObservadorEnvio> observadores;
    
    public SistemaObservableEnvio() {
        this.observadores = new ArrayList<>();
    }
    
    public void agregarObservador(ObservadorEnvio observador) {
        observadores.add(observador);
    }
    
    public void removerObservador(ObservadorEnvio observador) {
        observadores.remove(observador);
    }
    
    public void notificarCambio(String idEnvio, EstadoEnvio nuevoEstado) {
        for (ObservadorEnvio observador : observadores) {
            observador.actualizar(idEnvio, nuevoEstado);
        }
    }
}


