package collectionymaps;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class Test {

	public static void main(String[] args) {
		
		String cuentoZorro = CuentaCuentos.cuentoZorro();       
		String cuentoLechera = CuentaCuentos.cuentoLechera();
		
		
		
		arrayPalabras(cuentoZorro);
		
		
		System.out.println("\n");
			   
		arrayListPalabras(cuentoLechera);
		
		
		System.out.println("\n");
		
		hashSetPalabras(cuentoLechera);
		
		
		System.out.println("\n");
		
		treeSetPalabras(cuentoZorro);
		
		
		System.out.println("\n");
		
		mapConteoPalabras(cuentoLechera);

		System.out.println("\n");
		
		mapConteoPalabrasOrdenadas(cuentoLechera);
		
		System.out.println("\n");
		
		
	}
	
	
	
	
	
	public static String[] devuelvePalabras(String cuento) {
		
		cuento = cuento.replace(".", "")
				.replace(",", "")
				.replace("\n", " ");
		
		
		return cuento.split(" ");
	}
	
	
	public static String[] arrayPalabras(String cuento) {
		System.out.println("Array de palabras");
		System.out.println("=================");
				
		String[] palabras = devuelvePalabras(cuento);
		
		for (String palabra : palabras) {
			System.out.print("[" + palabra + "]");
			
		}
		
		System.out.printf("\nLista original tiene %d palabras.\n",palabras.length);

		
		return palabras;
		
		
		
	}
	

	
	public static List<String> arrayListPalabras(String cuento){
		System.out.println("ArrayList de palabras");
		System.out.println("=====================");
				
		String[] palabras = devuelvePalabras(cuento);
		
		List<String> lista = new ArrayList<>();
		

		
		for (String palabra : palabras) {
			if(!palabra.equals("")) {
				lista.add(palabra);
			}
			
		}
		
		
		for (String palabra : lista) {
			
			System.out.print("[" + palabra + "]");
		}
		
		System.out.printf("\nLista en ArrayList tiene %d palabras.\n",lista.size());

		
		return lista;
		
	}
	
	
	
	public static Set<String> hashSetPalabras(String cuento){
		System.out.println("HashSet de palabras");
		System.out.println("===================");
		
		String[] palabras = devuelvePalabras(cuento);
		
		Set<String> set = new HashSet<>();
		
		for (String palabra : palabras) {
			if(!palabra.equals("")) {
				set.add(palabra);	
			}
	
		}
		
		for (String palabra : set) {
			System.out.print("[" + palabra + "]");
			
		}
		System.out.printf("\nLista en HashSet tiene %d palabras.\n",set.size());
		
		return set;
		
		
	}
	
	
	
	
	public static Set<String> treeSetPalabras(String cuento){
		System.out.println("TreeSet de palabras");
		System.out.println("===================");
		
		String[] palabras = devuelvePalabras(cuento);
		
		List<String> lista = new ArrayList<>();
		
		for (String palabra : palabras) {
			if(!palabra.equals("")) {
				lista.add(palabra);
			}
		}
		
		Set<String> treeSet = new TreeSet<>(lista);
		System.out.println(treeSet);
		return treeSet;
		

		
	}
	
	
	public static Map<String, Integer> mapConteoPalabras(String cuento){
		System.out.println("Conteo de repeticiones de palabras");
		System.out.println("==================================");
		
		String[] palabras = devuelvePalabras(cuento);
		
		
		Map<String, Integer> mapList = new HashMap<>();
		
		for (String palabra : palabras) {
			if(!palabra.equals("")){
			
				if(mapList.containsKey(palabra)){
					mapList.put(palabra, mapList.get(palabra) + 1);
				}else {
					mapList.put(palabra, 1);
				}
				
			}
			
			
		}
		
		
		
		
		System.out.println(mapList);
		return mapList;
		
	}
	
	
	
	public static Map<String, Integer> mapConteoPalabrasOrdenadas(String cuento){
		System.out.println("Conteo de repeticiones de palabras ordenadas");
		System.out.println("============================================");
		
		String[] palabras = devuelvePalabras(cuento);
		
		
		Map<String, Integer> mapList = new TreeMap<>();
		
		for (String palabra : palabras) {
			if(!palabra.equals("")){
			
				if(mapList.containsKey(palabra)){
					mapList.put(palabra, mapList.get(palabra) + 1);
				}else {
					mapList.put(palabra, 1);
				}
				
			}
			
			
		}
		
		
		System.out.println(mapList);
		return mapList;
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
