package co.edu.uniquindio.proyectofinalp2.patterns.command;

import co.edu.uniquindio.proyectofinalp2.model.Empresa;
import co.edu.uniquindio.proyectofinalp2.model.Envio;
import co.edu.uniquindio.proyectofinalp2.patterns.singleton.PlataformaLogisticaSingleton;

/**
 * Comando concreto: crear envío
 */
public class ComandoCrearEnvio implements Comando {
    private Empresa empresa;
    private Envio envio;
    private boolean ejecutado = false;
    
    public ComandoCrearEnvio(Envio envio) {
        this.empresa = PlataformaLogisticaSingleton.getInstancia().getEmpresa();
        this.envio = envio;
    }
    
    @Override
    public void ejecutar() throws Exception {
        if (!ejecutado) {
            empresa.agregarEnvio(envio);
            ejecutado = true;
        }
    }
    
    @Override
    public void deshacer() throws Exception {
        if (ejecutado) {
            // Eliminar el envío (se podría guardar referencia previa)
            ejecutado = false;
        }
    }
}

