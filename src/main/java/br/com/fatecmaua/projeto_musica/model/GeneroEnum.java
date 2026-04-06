package br.com.fatecmaua.projeto_musica.model;

public enum GeneroEnum {
	
	FORRO("Forró"), TRIP_HOP("Trip-Hop"), 
	ROCK("Rock"), ELETRONICA("Eletrônica"), 
	JAZZ("Jazz"), SERTANEJO("Sertanejo"), 
	AXE("Axé"), POP("Pop"), MPB("MPB");
	
	GeneroEnum(String descricao){
		this.descricao = descricao;
	}
	
	private String descricao;
	
	public String getDescricao() {
		return this.descricao;
	}
	
}
