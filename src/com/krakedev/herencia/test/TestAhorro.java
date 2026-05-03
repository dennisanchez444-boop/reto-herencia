package com.krakedev.herencia.test;

import com.krakedev.herencia.Hija;
import com.krakedev.herencia.Hijo;
import com.krakedev.herencia.Padre;

public class TestAhorro {

	public static void main(String[] args) {
		Padre padre = new Padre();
        padre.ahorrar(200);
        padre.setNombre("Luis");
        System.out.println(padre);
        
        Hija hija = new Hija();
        hija.ahorrar(200);
        hija.setNombre("Kamila");
        System.out.println(hija);
        
        Hijo hijo = new Hijo();
        hijo.ahorrar(200);
        hijo.setNombre("Dennis");
        System.out.println(hijo);
	}

}
