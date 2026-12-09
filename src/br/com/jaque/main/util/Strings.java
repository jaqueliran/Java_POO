package br.com.jaque.main.util;

public class Strings {
	public String concatena(String a, String b) {
		return a + b;
	}
	
	public int contaLetras(String texto) {
		return texto.length();
	}
	
	public boolean palindromo(String s) {
		String tratada = s.replaceAll(" ", "").toLowerCase();
		int length = tratada.length();
		for (int i = 0; i < length / 2; i ++ ) {
			char x = tratada.charAt(i);
			char y = tratada.charAt(length - i - 1 ); 
			
			if (x != y) {
				return false;
			
			}
	
			
		}
		return true;
	}
} 
