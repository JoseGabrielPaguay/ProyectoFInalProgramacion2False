package co.edu.uniquindio.proyectofinalp2.patterns.command;

/**
 * PATRÓN COMMAND (RF-044.3)
 * Interface que encapsula una acción como un objeto.
 */
public interface Comando {
    void ejecutar() throws Exception;
    void deshacer() throws Exception;
}


