package excepciones;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Jaula {

	private static int nextId = 1;
	private int id;
	private boolean puertaAbierta;
	private boolean puertaAtascada;
	private int capacidad;
	private List<Pajaro> listaPajaros = new ArrayList<>(); 
	
	private Random r = new Random();
	
	
	
	public Jaula() {
		this.id = nextId++;
		this.puertaAbierta = false;
		this.puertaAtascada = false;
		this.capacidad = 3 + r.nextInt(3);
		
	}

	
	public void estropearPuerta() {
		puertaAtascada = true;
	}


	public boolean isPuertaAtascada() {
		return puertaAtascada;
	}


	@Override
	public String toString() {
		
		
		String resultado = String.format("J-%d, %s",
				id, this.listaPajaros.toString());
		
		return resultado;
		
		
	}


	public int contarPajaros() {
		return listaPajaros.size();
		
	}
	
	
	public boolean haySitio() {
		return capacidad != listaPajaros.size();
	}
	
	public boolean hayPajaros() {
		return listaPajaros.size() != 0;
	}
	
	
	
	public void metePajaro(Pajaro pajaro) throws EspacioInsuficienteException {
		if (haySitio()) {
			listaPajaros.add(pajaro);
		}else {
			throw new EspacioInsuficienteException();
		}
		
	}


	public Pajaro salePajaro() {
		return listaPajaros.removeFirst();
		
	}
	
	public void abrirPuerta() throws PuertaAtascadaException {
		if(puertaAtascada) {
			throw new PuertaAtascadaException();
		}
		puertaAbierta = true;
	}

	public void cerrarPuerta() throws PuertaAtascadaException {
		if(!puertaAtascada) {
			puertaAbierta = false;
		}else {
			throw new PuertaAtascadaException();
		}
	}
	
	

}
