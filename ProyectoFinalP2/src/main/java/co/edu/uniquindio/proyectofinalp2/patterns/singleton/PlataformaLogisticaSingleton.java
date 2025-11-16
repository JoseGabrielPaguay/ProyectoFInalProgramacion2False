package co.edu.uniquindio.proyectofinalp2.patterns.singleton;

import co.edu.uniquindio.proyectofinalp2.model.Empresa;

/**
 * PATRÓN SINGLETON (RF-042.1)
 * Garantiza una única instancia de Empresa en toda la aplicación.
 * Evita duplicación de recursos y asegura consistencia.
 */
public class PlataformaLogisticaSingleton {
    private static PlataformaLogisticaSingleton instancia;
    private Empresa empresa;
    
    private PlataformaLogisticaSingleton() {
        this.empresa = new Empresa();
    }
    
    public static PlataformaLogisticaSingleton getInstancia() {
        if (instancia == null) {
            instancia = new PlataformaLogisticaSingleton();
        }
        return instancia;
    }
    
    public Empresa getEmpresa() {
        return empresa;
    }
    
    public void reset() {
        instancia = null;
    }
}


