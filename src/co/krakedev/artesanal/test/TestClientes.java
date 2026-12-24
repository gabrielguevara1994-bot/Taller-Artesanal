
package co.krakedev.artesanal.test;

import co.krakedev.artesanal.NegocioMejorado;

public class TestClientes {

    public static void main(String[] args) {

        NegocioMejorado negocio = new NegocioMejorado();

        negocio.registrarCliente("Mario", "1234567890");
        negocio.registrarCliente("Andres", "0987654321");

        System.out.println("Clientes registrados: " 
                + negocio.getClientes().size());

        System.out.println("Codigo del primer cliente: "
                + negocio.getClientes().get(0).getCodigo());

        System.out.println("Codigo del segundo cliente: "
                + negocio.getClientes().get(1).getCodigo());
    }
}
