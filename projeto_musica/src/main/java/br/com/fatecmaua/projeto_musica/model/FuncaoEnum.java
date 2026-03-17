package br.com.fatecmaua.projeto_musica.model;

public enum FuncaoEnum {
	VOCALISTA("Vocalista"), BATERISTA("Baterista"), 
	GUITARRISTA("Guitarrista"), BAIXISTA("Baixista"), 
	PIANISTA("Pianista"), TECLADISTA("Tecladista"), 
	DJ("DJ"), PERCUSSIONISTA("Percussionista"), 
	SANFONISTA("Sanfonista");

	
		
	FuncaoEnum (String descricao){
		this.descricao = descricao;
		
	}
	private String descricao;
	
	public String getDescricao() {
		return this.descricao;
	}
	
	}

