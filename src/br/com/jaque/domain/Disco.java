package br.com.jaque.domain;

// esse é um POJO - Plain Old Java Object

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


public class Disco { // construtor

	private Pessoa artista;
	private String titulo;
	private List< Faixa > faixas;
	private Pessoa produtor;
		
		

	
	public Disco() {
		this.artista = new Pessoa();
		this.titulo = "";
		this.faixas = new ArrayList<>(); 
		this.produtor = new Pessoa();
	}
	
	
	public Disco( Pessoa artista, String titulo) {
		this.artista = artista;
		this.titulo = titulo;
		this.faixas = new ArrayList< >(); 
		this.produtor = new Pessoa();
		}
	
	
	public Disco (Pessoa artista, String titulo, List< Faixa > faixas) {
		this.artista = artista;
		this.titulo = titulo;
		this.faixas = faixas;
		this.produtor = new Pessoa();
	}
	
	public Disco (Pessoa artista, String titulo, List< Faixa > faixas, Pessoa produtor ) {
		this.artista = artista;
		this.titulo = titulo;
		this.faixas = faixas;
		this.produtor = produtor;
	}
	
	public Pessoa getArtista() {
		return artista; 
	}
	
	public String getTitulo() {
		return titulo;
	}
	
	
	public void setArtista( Pessoa artistaNovo ) {
		this.artista = artistaNovo;
	}
	
	public void setTitulo (String titulo ) {
		this.titulo = titulo;
	}

	public List<Faixa> getFaixas() {
		return faixas;
		
	}
	
	public Pessoa getProdutor() {
		return produtor;
	}
	
	public void setProdutor (Pessoa produtor) {
		this.produtor = produtor;
	}
	
	
	
	public void setFaixas (List<Faixa> faixas) {
		this.faixas = faixas;
		
	}
	
	public void adicionaFaixa( Faixa faixa ) {
		this.faixas.add(faixa);
	}
	
	public void removeFaixa(String faixa) {
	for (Faixa f : faixas) {
	if(	f.getNome().equals(faixa)) {
		this.faixas.remove(f);
		return;
	}
		
	}
	
	}
	
	public void removeFaixa(int numFaixa) {
		this.faixas.remove(numFaixa);
	}


	@Override
	public String toString() {
		return "Disco [artista=" + artista + ", titulo=" + titulo + ", faixas=" + faixas + "]";
	}


	@Override
	public int hashCode() {
		return Objects.hash(artista, faixas, titulo);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj) 				// sou eu?
			return true;
		if (obj == null)
			return false;				// existe?
		if (getClass() != obj.getClass()) // é a mesma classe?
			return false;
		Disco other = (Disco) obj; 								//cast - trate como obj dessa classe
		return Objects.equals(artista, other.artista) && Objects.equals(faixas, other.faixas) 		// tem os mesmos atributos?
				&& Objects.equals(titulo, other.titulo) && Objects.equals(produtor, other.produtor);
	}
	
	
}
