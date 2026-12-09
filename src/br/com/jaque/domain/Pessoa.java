package br.com.jaque.domain;

import java.util.ArrayList;
import java.util.List;

public class Pessoa {
	
	private long codigo;				// atributos classe - geral pois aqui entram desde artistas a produtores
	private String nome;
	private List<String> pseudonimos;
	private String nacionalidade;
	//private List<String> funcao;
	//private List<String> banda;
	
	
	public Pessoa() {
		this.codigo = -1;
		this.nome = "";
		this.pseudonimos = new ArrayList<>();
		this.nacionalidade = "";
	}
	
	
	public Pessoa(long codigo, String nome) {
		this.codigo = codigo;
		this.nome = nome;
		this.pseudonimos = new ArrayList<>();
		this.nacionalidade = "";
	}

	public Pessoa(long codigo, String nome, List<String> pseudonimos ) {
		this.codigo = codigo; 
		this.nome = nome;
		this.pseudonimos = pseudonimos;
		this.nacionalidade = "";
	}
	
	public Pessoa( long codigo, String nome, List<String> pseudonimos, String nacionalidade) {
		this.codigo = codigo; 
		this.nome = nome;
		this.pseudonimos = pseudonimos;
		this.nacionalidade = nacionalidade;
	}
	
	
	
	public long getCodigo() {
		return codigo;
	}

	public void setCodigo(long codigo) {
		this.codigo = codigo;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public List<String> getPseudonimos() {
		return pseudonimos;
	}

	public void setPseudonimos(List<String> pseudonimos) {
		this.pseudonimos = pseudonimos;
	}

	public String getNacionalidade() {
		return nacionalidade;
	}

	public void setNacionalidade(String nacionalidade) {
		this.nacionalidade = nacionalidade;
	}


	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (o == null) {
			return false;
		}
		if (getClass()  != o.getClass() ) {
			return false;
		}
		Pessoa fulano = (Pessoa)o;
		return (this.codigo == fulano.getCodigo() ) ? true :false;		//ternario - outra forma de escrever if else
		
	}
	
	//lição de casa - Classe Artista — uma pessoa ou banda, com uma lista de pessoas que pode estar vazia, e ligar isso no Disco
	//colocar num repositorio (sem os arquivos da IDE .gitignore)
	
	
	
	
	
	
	
	
}

/*
 * PESSOA — Jack White
 *
 * nome:          John Anthony Gillis (nome de batismo) — "Jack White" (nome artistico)
 * nacionalidade: norte-americano — Detroit, Michigan, EUA — 09/07/1975
 * pseudonimos:   ["Jack White", "Jack White III"]
 *              
 *
 * funcao por banda:
 *   The White Stripes    -> vocal, guitarra e composicao
 *   The Raconteurs       -> vocal, guitarra e composicao (divide o vocal com Brendan Benson)
 *   The Dead Weather     -> bateria e vocal
 *   Carreira solo        -> vocal, guitarra e composicao
 *   Third Man Records    -> fundador, produtor e dono do selo
 */

	

	

