package br.com.jaque.main;

import java.util.ArrayList;
import br.com.jaque.domain.Faixa;
import java.util.List;

import br.com.jaque.domain.Disco;
import br.com.jaque.main.util.Maths; 
import br.com.jaque.main.util.Strings;
import br.com.jaque.main.util.TorF; 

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
		System.out.println(um.getArtista());
		System.out.println(um.getTitulo());
		um.setArtista("Boards of Canada");
		um.setTitulo("Tomorrow's Harvest");
	
		
		um.adicionaFaixa(new Faixa("Gemini", 652));
		um.adicionaFaixa(new Faixa("Reach for the Dead", 564));
		um.adicionaFaixa(new Faixa("White Cyclosa", 8475));
		um.adicionaFaixa(new Faixa("Jacquard Causeway", 4854));
		um.adicionaFaixa(new Faixa("Telepath", 784));
		
		System.out.println(um);
		
		um.removeFaixa(0);
		um.removeFaixa("Telepath");
		System.out.println(um);
		
		String nomeDisco = "Inferno";
		String nomeArtista = "Boards of Canada";
		List<Faixa> nomeFaixas = new ArrayList<>(); 
		
		nomeFaixas.add(new Faixa("Introit", 5487));
		nomeFaixas.add(new Faixa("Prophecy At 1420 MHz", 554));
		nomeFaixas.add(new Faixa("Hydrogen Helium Lithium Leviathan", 555));
		nomeFaixas.add(new Faixa("Age Of Capricorn", 666));
		nomeFaixas.add(new Faixa("Father And Son", 777));
		
		Disco dois = new Disco(nomeArtista, nomeDisco, nomeFaixas);
		System.out.println(dois);
		
		um.setArtista(nomeArtista);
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
		
		//Pessoa p = new Pessoa(001, "Jack White", List<Guitarra, vocal, composicao">,"The White Stripes" )
				//ERRADO NÃO É ASSIM QUE SE DECLARA LISTA
				//List<String> listaBandas = new ArrayList<>();
		
		
		
		
		
		
	} // fim do método

	
} //fim da classe