package br.com.jaque.main;

import java.util.ArrayList;
import br.com.jaque.domain.Faixa;
import br.com.jaque.domain.Pessoa;

import java.util.List;

import br.com.jaque.domain.Disco;
import br.com.jaque.main.util.Maths; 
import br.com.jaque.main.util.Strings;
import br.com.jaque.main.util.TorF; 
import br.com.jaque.domain.Artista;

public class Hello1 {

	public static void main(String[] args) { // Método principal inicia a execução do aplicativo Java
		
		Maths instance = new Maths(); //Cria um novo objeto dentro de Maths
		
		int valor =  instance.soma(5,9); // cria variável que vai guardar o valor da soma e manda somar
		System.out.println(valor);
		
		Maths object = new Maths();
		int resto = object.resto(13,2);
		System.out.println(resto);
		
	
		double quebrado = object.decimal(33,2);
		System.out.println(quebrado);
		
		Strings waldir = new Strings();
		String frase = waldir.concatena("hello", "world");
		System.out.println(frase);
		
		Strings word = new Strings();
		int quantidade = word.contaLetras("pneumoultramicroscopicossilicovulcanoconiótico");
		System.out.println(quantidade);
		
		TorF termo = new TorF();
		System.out.println( termo.maiorDeIdade( 20 ));
		System.out.println( termo.maiorDeIdade( 15 ));
		
		Boolean palavra = waldir.palindromo("Magnesio INositol");
		System.out.println(palavra);
		
		Disco um = new Disco();
		um.setCodigo(1);
		System.out.println(um.getArtista());
		System.out.println(um.getTitulo());
		
		Artista soad = new  Artista(1, "System of a down");
		List<Faixa> nomeFaixas = new ArrayList<>(); 
		
		um.setArtista(soad);
		
		um.setTitulo("Mesmerize");
	
		
		
		um.adicionaFaixa(new Faixa("Soldier side", 652));
		um.adicionaFaixa(new Faixa("B.Y.O.B.", 564));
		um.adicionaFaixa(new Faixa("Revenga", 8475));
		um.adicionaFaixa(new Faixa("Cigaro", 4854));
		um.adicionaFaixa(new Faixa("Radio/Video", 784));
		um.adicionaFaixa(new Faixa("This cocaine makes me feel like I'm on this song ", 884));
		um.adicionaFaixa(new Faixa("Violent pornography ", 783));
		um.adicionaFaixa(new Faixa("Question! ", 5555));
		um.adicionaFaixa(new Faixa("Sad status ", 724));
		um.adicionaFaixa(new Faixa("Ols school Hollywood ", 284));
		um.adicionaFaixa(new Faixa("Lost in Hollywood ", 2001));
		
		
		System.out.println(um);
		
		um.removeFaixa(0);
		um.removeFaixa("Revenga");
		System.out.println(um);
		
		String nomeDisco = "Inferno";
		
		List<Pessoa> integrantes = new ArrayList<>();
		integrantes.add(new Pessoa(1, "Serj Tankian"));
		integrantes.add(new Pessoa(2, "Daron Malakian"));
		integrantes.add(new Pessoa(3, "Shavo Odadjian"));
		integrantes.add(new Pessoa(4, "John Dolmayan"));
		soad.setPessoas(integrantes);
		
		
		
		nomeFaixas.add(new Faixa("Introit", 5487));
		nomeFaixas.add(new Faixa("Prophecy At 1420 MHz", 554));
		nomeFaixas.add(new Faixa("Hydrogen Helium Lithium Leviathan", 555));
		nomeFaixas.add(new Faixa("Age Of Capricorn", 666));
		nomeFaixas.add(new Faixa("Father And Son", 777));
		
		Disco dois = new Disco(soad, nomeDisco, nomeFaixas);
		dois.setCodigo(2);
		System.out.println(dois);
		
		um.setArtista(soad);
		um.setTitulo(nomeDisco);
		um.setFaixas(nomeFaixas);
		System.out.println(um);
		
		Disco tres = um;
		
		Boolean umEtres = um == tres;
		Boolean mesmo = um == dois;
		Boolean iguais = um.equals(dois);
		System.out.println(" Disco 1 é igual ao disco 2: " + iguais);
		System.out.println(" Disco 1 é o mesmo que o disco 2: " + mesmo);
		System.out.println(" Disco 1 é o mesmo que disco 3:" + umEtres );
		
	
		
		
		
		
		
		
	} // fim do método

	
} //fim da classe