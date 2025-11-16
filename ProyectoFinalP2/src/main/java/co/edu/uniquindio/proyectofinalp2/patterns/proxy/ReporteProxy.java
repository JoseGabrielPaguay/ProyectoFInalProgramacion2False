package co.edu.uniquindio.proyectofinalp2.patterns.proxy;

import co.edu.uniquindio.proyectofinalp2.dto.ReporteDTO;
import co.edu.uniquindio.proyectofinalp2.model.TipoUsuario;
import co.edu.uniquindio.proyectofinalp2.model.Usuario;

import java.time.LocalDateTime;
import java.util.List;

/**
 * PATRÓN PROXY (RF-043.3)
 * Controla el acceso a reportes y carga bajo demanda.
 * Actúa como intermediario, controlando permisos.
 */
public class ReporteProxy {
    private ReporteReal reporteReal;
    private Usuario usuario;
    
    public ReporteProxy(Usuario usuario) {
        this.usuario = usuario;
    }
    
    public List<ReporteDTO> generarReporte(String tipoReporte, LocalDateTime fechaInicio, 
                                           LocalDateTime fechaFin) throws Exception {
        // Verificar permisos
        if (!tienePermisos()) {
            throw new SecurityException("Usuario no autorizado para generar reportes");
        }
        
        // Crear instancia del reporte real solo si es necesario
        if (reporteReal == null) {
            reporteReal = new ReporteReal();
        }
        
        // Delegar al reporte real
        return reporteReal.generarReporte(tipoReporte, fechaInicio, fechaFin);
    }
    
    private boolean tienePermisos() {
        return usuario != null && usuario.getTipoUsuario() == TipoUsuario.ADMINISTRADOR;
    }
}


