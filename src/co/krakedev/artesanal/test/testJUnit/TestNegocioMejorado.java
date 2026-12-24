
package co.krakedev.artesanal.test.testJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import co.krakedev.artesanal.Cliente;
import co.krakedev.artesanal.Maquina;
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
    
    @Test
    public void testRecuperarMaquinaExistente() {

        NegocioMejorado negocio = new NegocioMejorado();

        negocio.agregarMaquina("Pilsener", "Rubia", 0.02);

        Maquina maquina = negocio.getMaquinas().get(0);

        String codigo = maquina.getCodigo();

        Maquina resultado = negocio.recuperarMaquina(codigo);

        assertEquals(maquina, resultado);
     
    }
    
    @Test
    public void testRecuperarMaquinaNoExistente() {

        NegocioMejorado negocio = new NegocioMejorado();

        Maquina resultado = negocio.recuperarMaquina("M-999");

        assertNull(resultado);
    }
    
    @Test
    public void testMaquinaDuplicada() {

        NegocioMejorado negocio = new NegocioMejorado() {

            @Override
            public String generarCodigo() {
                return "M-25";
            }
        };

        boolean primera = negocio.agregarMaquina(
            "Pilsener", "Rubia", 0.02
        );

        boolean segunda = negocio.agregarMaquina(
            "Club", "Negra", 0.03
        );

        assertTrue(primera);

        assertFalse(segunda);

        assertEquals(1, negocio.getMaquinas().size());
    }
    
    @Test
    public void testConsumirCerveza() {

        NegocioMejorado negocio = new NegocioMejorado();

        negocio.agregarMaquina("Pilsener", "Rubia", 0.002);

        negocio.registrarCliente("Mario", "1234567890");

        negocio.cargarMaquinas();

        Maquina maquina = negocio.getMaquinas().get(0);

        Cliente cliente = negocio.buscarClientePorCodigo(100);

        negocio.consumirCerveza(
            100, maquina.getCodigo(), 100
        );

        assertEquals(9700, maquina.getCantidadActual(), 0.001);

        assertEquals(0.2, cliente.getTotalConsumido(), 0.001);

        negocio.consumirCerveza(
            100, maquina.getCodigo(), 200
        );

        assertEquals(9500, maquina.getCantidadActual(), 0.001);

        assertEquals(0.6, cliente.getTotalConsumido(), 0.001);
    }
    
    @Test
    public void testConsultarValorVendido() {

        NegocioMejorado negocio = new NegocioMejorado();

        negocio.agregarMaquina("Pilsener", "Rubia", 0.002);

        negocio.registrarCliente("Mario", "1234567890");

        negocio.registrarCliente("Andres", "0987654321");

        negocio.cargarMaquinas();

        Maquina maquina = negocio.getMaquinas().get(0);

        negocio.consumirCerveza(
            100, maquina.getCodigo(), 100
        );

        negocio.consumirCerveza(
            101, maquina.getCodigo(), 200
        );

        double total = negocio.consultarValorVendido();

        assertEquals(0.6, total, 0.001);
    }
}
