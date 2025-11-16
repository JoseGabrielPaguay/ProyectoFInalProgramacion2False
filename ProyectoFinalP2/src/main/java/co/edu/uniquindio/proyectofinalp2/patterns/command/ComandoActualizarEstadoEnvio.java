package co.edu.uniquindio.proyectofinalp2.patterns.command;

import co.edu.uniquindio.proyectofinalp2.exceptions.PlataformaLogisticaException;
import co.edu.uniquindio.proyectofinalp2.model.Empresa;
import co.edu.uniquindio.proyectofinalp2.model.Envio;
import co.edu.uniquindio.proyectofinalp2.model.EstadoEnvio;
import co.edu.uniquindio.proyectofinalp2.patterns.singleton.PlataformaLogisticaSingleton;

/**
 * Comando concreto: actualizar estado de envío
 */
public class ComandoActualizarEstadoEnvio implements Comando {
    private Empresa empresa;
    private String idEnvio;
    private EstadoEnvio nuevoEstado;
    private EstadoEnvio estadoAnterior;
    private boolean ejecutado = false;
    
    public ComandoActualizarEstadoEnvio(String idEnvio, EstadoEnvio nuevoEstado) {
        this.empresa = PlataformaLogisticaSingleton.getInstancia().getEmpresa();
        this.idEnvio = idEnvio;
        this.nuevoEstado = nuevoEstado;
    }
    
    @Override
    public void ejecutar() throws Exception {
        if (!ejecutado) {
            Envio envio = empresa.buscarEnvioPorId(idEnvio);
            if (envio == null) {
                throw new PlataformaLogisticaException("Envío no encontrado");
            }
            estadoAnterior = envio.getEstado();
            empresa.actualizarEstadoEnvio(idEnvio, nuevoEstado);
            ejecutado = true;
        }
    }
    
    @Override
    public void deshacer() throws Exception {
        if (ejecutado && estadoAnterior != null) {
            empresa.actualizarEstadoEnvio(idEnvio, estadoAnterior);
            ejecutado = false;
        }
    }
}


