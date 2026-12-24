package co.krakedev.artesanal;

import java.util.ArrayList;

public class NegocioMejorado {
	
	 private ArrayList<Maquina> maquinas =new ArrayList<>();
	 private ArrayList<Cliente> clientes = new ArrayList<>();

	 private int ultimoCodigo = 100;

	    public ArrayList<Maquina> getMaquinas() {
	        return maquinas;
	    }

	    public void setMaquinas(ArrayList<Maquina> maquinas) {
	        this.maquinas = maquinas;
	    }

	    public String generarCodigo() {

	        int numero = (int)(Math.random() * 100) + 1;

	        String codigo = "M-" + numero;

	        return codigo;
	    }
	    
	    public boolean agregarMaquina(String nombreCerveza,
	            String descripcion, double precioPorMl) {

	        String codigo = generarCodigo();

	        if (recuperarMaquina(codigo) != null) {
	            return false;
	        }

	        Maquina maquina = new Maquina(
	            nombreCerveza, descripcion, precioPorMl, codigo
	        );

	        maquinas.add(maquina);

	        return true;
	    }
	    
	    public void cargarMaquinas() {

	        for (int i = 0; i < maquinas.size(); i++) {

	            Maquina maquina = maquinas.get(i);

	            maquina.llenarMaquina();
	        }
	    }
	    
	    public Maquina recuperarMaquina(String codigo) {

	        for (int i = 0; i < maquinas.size(); i++) {

	            Maquina maquina = maquinas.get(i);

	            if (maquina.getCodigo().equals(codigo)) {

	                return maquina;
	            }
	        }

	        return null;
	    }
	   
	    public void registrarCliente(String nombre, String cedula) {

	        Cliente cliente = new Cliente(nombre, cedula);

	        cliente.setCodigo(ultimoCodigo);

	        ultimoCodigo++;

	        clientes.add(cliente);
	    }
	    
	    public ArrayList<Cliente> getClientes() {
	        return clientes;
	    }
	    
	    public Cliente buscarClientePorCedula(String cedula) {

	        for (int i = 0; i < clientes.size(); i++) {

	            Cliente cliente = clientes.get(i);

	            if (cliente.getCedula().equals(cedula)) {

	                return cliente;
	            }
	        }

	        return null;
	    }
	    
	    public Cliente buscarClientePorCodigo(int codigo) {

	        for (int i = 0; i < clientes.size(); i++) {

	            Cliente cliente = clientes.get(i);

	            if (cliente.getCodigo() == codigo) {

	                return cliente;
	            }
	        }

	        return null;
	    }
	    
	    public void consumirCerveza(int codigoCliente,
	            String codigoMaquina, double cantidad) {

	        Maquina maquina = recuperarMaquina(codigoMaquina);

	        Cliente cliente = buscarClientePorCodigo(codigoCliente);

	        if (maquina == null || cliente == null) {
	            return;
	        }

	        double valorConsumido = maquina.servirCerveza(cantidad);
	        registrarConsumo(cliente, valorConsumido);
	    }
	    
	    public void registrarConsumo(Cliente cliente, double valorConsumido) {

	        double totalAnterior = cliente.getTotalConsumido();

	        double nuevoTotal = totalAnterior + valorConsumido;

	        cliente.setTotalConsumido(nuevoTotal);
	    }
	    
	    public double consultarValorVendido() {

	        double totalVendido = 0;

	        for (int i = 0; i < clientes.size(); i++) {

	            Cliente cliente = clientes.get(i);

	            totalVendido = totalVendido + cliente.getTotalConsumido();
	        }

	        return totalVendido;
	    }
}
