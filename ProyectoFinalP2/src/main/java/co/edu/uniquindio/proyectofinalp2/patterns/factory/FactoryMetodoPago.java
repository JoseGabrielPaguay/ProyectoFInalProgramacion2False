package co.edu.uniquindio.proyectofinalp2.patterns.factory;

import co.edu.uniquindio.proyectofinalp2.model.MetodoPago;
import co.edu.uniquindio.proyectofinalp2.model.TipoPago;

/**
 * PATRÓN FACTORY METHOD (RF-042.2)
 * Centraliza la creación de objetos MetodoPago.
 * Permite extender a nuevos métodos de pago sin modificar código existente.
 */
public class FactoryMetodoPago {
    
    public static MetodoPago crearMetodoPago(String idMetodoPago, String numeroTarjeta, 
                                              String titular, TipoPago tipoPago) {
        MetodoPago metodo = new MetodoPago();
        metodo.setIdMetodoPago(idMetodoPago);
        metodo.setNumeroTarjeta(numeroTarjeta);
        metodo.setTitular(titular);
        metodo.setTipoPago(tipoPago);
        
        return metodo;
    }
    
    public static MetodoPago crearMetodoPagoEfectivo(String idMetodoPago, String titular) {
        return crearMetodoPago(idMetodoPago, null, titular, TipoPago.EFECTIVO);
    }
    
    public static MetodoPago crearMetodoPagoTarjeta(String idMetodoPago, String numeroTarjeta, 
                                                     String titular, boolean esCredito) {
        TipoPago tipo = esCredito ? TipoPago.TARJETA_CREDITO : TipoPago.TARJETA_DEBITO;
        return crearMetodoPago(idMetodoPago, numeroTarjeta, titular, tipo);
    }
}


