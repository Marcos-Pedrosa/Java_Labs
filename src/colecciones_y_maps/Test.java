package colecciones_y_maps;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class Test {

	public static void main(String[] args) {
		String frase = "La casa de la pradera    es, de todos.";
		// Sobre String hay un metodo split
		
		frase = frase.toLowerCase();
		frase = frase.replace(".", "");
		frase = frase.replace(",", "");		
		
		String[] palabras = frase.split(" "); 

		
		List<String> listaPalabras = new ArrayList<>();
		
		
		
		for (String palabra : palabras) {
			if(!palabra.equals(""))
			listaPalabras.add(palabra);

		}
		System.out.println(listaPalabras);
		
		
		
		
		// Conjunto de palabras únicas
		
		Set<String> setPalabras = new HashSet<>();
		
		for (String palabra : listaPalabras) {
			setPalabras.add(palabra);
		}
		System.out.println(setPalabras);
		
		
		
		Set<String> setPalabrasOrdenado = new TreeSet<>(listaPalabras);
		System.out.println(setPalabrasOrdenado);
		
		
		
		// Mapas
		
		
		Map<String,Integer> conteoPalabras = new HashMap<>();
		
		for (String palabra : listaPalabras) {
			if(conteoPalabras.containsKey(palabra)) {
				// sumo 1
				int valor = conteoPalabras.get(palabra) + 1;
				
				conteoPalabras.put(palabra, valor);
				
			}else {
				conteoPalabras.put(palabra, 1);

			}
	
			
		}
		
		System.out.println(conteoPalabras);

		
	}

}
