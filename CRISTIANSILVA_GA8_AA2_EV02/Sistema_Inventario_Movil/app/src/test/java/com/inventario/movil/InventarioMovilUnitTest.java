package com.inventario.movil;

import com.inventario.movil.model.Producto;
import org.junit.Test;
import static org.junit.Assert.*;

public class InventarioMovilUnitTest {

    @Test
    public void calcularSubtotal_retornaValorCorrecto() {
        Producto producto = new Producto("INV-005", "Router Wi-Fi 6", "Redes", 4, 250000.0);
        assertEquals(1000000.0, producto.calcularSubtotal(), 0.01);
    }

    @Test(expected = IllegalArgumentException.class)
    public void crearProducto_cantidadNegativa_lanzaExcepcion() {
        new Producto("INV-006", "Cable UTP", "Redes", -3, 15000.0);
    }
}
