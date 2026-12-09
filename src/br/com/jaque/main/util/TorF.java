package br.com.jaque.main.util;

public class TorF {
	
	// espaço conta como caractere? sim
	// palavras - ovo | caracteres 3 indice 2
	// frase - mega bobagem | caracteres 12 indice 11
	// frase - socorram-me subi no onibus em marrocos | caracteres 38 indice 37
	
	public boolean maiorDeIdade( int idade ) {
		if ( idade < 18 )
			return false;
		return true;
	}
	
}
