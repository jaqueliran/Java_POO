package br.com.jaque.domain;

import java.time.Duration;
import java.util.Objects;

public class Faixa {
	
	private String nome;					//parametros
	private Duration duracao;

	
	public Faixa( ) {						// metodo construtor sem parametros
		this.nome = "";
		this.duracao = Duration.ofSeconds(0); 
	}
	
		
	public Faixa( String nome, int duracaoSegundos) { 		//metodo construtor com parametros
		this.nome = nome;
		this.duracao = Duration.ofSeconds(duracaoSegundos);
		
		
	}
	
	public String getNome() { 								// método getter
		return nome; 
	}
	
	public Duration getDuracao() {
		return duracao;
	}
	
	public void setNome(String artistaNome) {			// método setter
		this.nome = artistaNome;
	}
	
	public void setDuracao( Duration duracao) {
		this.duracao = duracao;
	}


	@Override
	public boolean equals(Object obj) {				//equals - compara dosi objetos, se é o mesmo; se é o próprio (?)
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Faixa other = (Faixa) obj;
		return duracao == other.duracao && Objects.equals(nome, other.nome);
	}
	
	public String toString() {						// converte objeto em texto , boa prática usar com override junto
		long minutos = duracao.toMinutes();
		long segundos = duracao.toSecondsPart();
		return String.format("%s %02d:%02d", nome, minutos, segundos);
		
	}
	
}

