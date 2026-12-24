
package co.krakedev.artesanal.test.testJUnit;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import co.krakedev.artesanal.NegocioMejorado;

public class TestNegocioMejorado {

    @Test
    public void testGenerarCodigo() {

        NegocioMejorado negocio = new NegocioMejorado();

        String codigo = negocio.generarCodigo();

        System.out.println(codigo);

        assertTrue(codigo.startsWith("M-"));

        int numero = Integer.parseInt(codigo.substring(2));

        assertTrue(numero >= 1 && numero <= 100);
    }
}
