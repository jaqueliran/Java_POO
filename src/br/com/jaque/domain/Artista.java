package br.com.jaque.domain;

import java.util.ArrayList;
import java.util.List;


public class Artista {

	private long codigo;
	private String nome;
	private List<Pessoa> pessoas;							//atributos
	
	
	public Artista() {
		this.codigo = -1;
		this.nome = "";
		this.pessoas = new ArrayList<>();					//método construtor vazio
	
	}
	
	public Artista(long codigo, String nome) {
		this.codigo = codigo;							//método construtor com um parametro/atributo???
		this.nome = nome;
		this.pessoas = new ArrayList<>();	
		
	}
	
	
	public Artista(long codigo, String nome, List<Pessoa> pessoas) {
		this.codigo = codigo;
		this.nome = nome;
		this.pessoas = pessoas;								//método construtor com todos coisos
	
	}
	
	public long getCodigo() {
		return codigo;
	}
	
	public void setCodigo(long codigo) {
		this.codigo = codigo;
	}

	public String getNome() {								//getters e setters
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public List<Pessoa> getPessoas() {
		return pessoas;
	}

	public void setPessoas(List<Pessoa> pessoas) {
		this.pessoas = pessoas;
	}
	
	
	
	public boolean equals(Object p) {
		if (this == p) {
			return true;
		}
		if (p == null) {
			return false;
		}
		if (getClass()  != p.getClass() ) {
			return false;
		}
		Artista sicrano = (Artista)p;
		return (this.codigo== sicrano.getCodigo() ) ? true :false;		//ternario - outra forma de escrever if else
		
	}

	@Override
	public String toString() {
		return "Artista [codigo="+ codigo + ", nome=" + nome + ", pessoas=" + pessoas + "]";
	}
	
	
	
	
}


