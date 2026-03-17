package br.com.fatecmaua.projeto_musica.model;

public enum GeneroEnum {
	
	FORRO("Forró"), TRI_HOP("Trip-hop"), ROCK("Rock"), ELETRONICA("Eletrônica"), JAZZ("Jazz"), SERTANEJO("Sertanejo"), AXE("Axe"), POP("Pop");
	
	GeneroEnum(String descricao){
		this.descricao = descricao;
	}
	
	private String descricao;
	
	public String getDescricai() {
		return this.descricao;
	}
}
