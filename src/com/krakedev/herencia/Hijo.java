package com.krakedev.herencia;

public class Hijo extends Padre {
	private int juguetes;

	public Hijo() {
		super();
		this.juguetes = 3;
	}

	@Override
	public void ahorrar(double monto) {
		super.ahorrar(monto * 0.5);
	}

	public int getJuguetes() {
		return juguetes;
	}

	public void setJuguetes(int juguetes) {
		this.juguetes = juguetes;
	}
	
	@Override
	public String toString() {
	    return super.toString() + ", Juguetes: " + juguetes;
	}
}
