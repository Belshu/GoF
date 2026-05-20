package com.ejemplo.prototype;

import java.util.HashMap;
import java.util.Map;

import com.ejemplo.domain.Producto;

public class PrototipoProductoRegistry {
	private Map<String, Producto> prototipos = new HashMap<>();
	
	public PrototipoProductoRegistry () {
		prototipos.put("teclado", new Producto(0, "Teclado base", 20.00, 0));
        prototipos.put("raton", new Producto(0, "Ratón base", 10.00, 0));
        prototipos.put("monitor", new Producto(0, "Monitor base", 120.00, 0));
	}
	
	public Producto crearProductoDesdePrototipo(String tipo) {
		Producto prototipo = prototipos.get(tipo);
		
		if(prototipo == null) {
			return null;
		}
		
		return prototipo.clonar();
	}
}
