package br.com.fatecmaua.projeto_musica.model;

public enum FuncaoEnum {
	
	VOCALISTA("Vocalista"), BATERISTA("Baterista"), 
	GUITARRISTA("Guitarrista"),BAIXISTA("Baixista"),
	TECLADISTA("Tecladista"), DJ("DJ"),
	PERCUSSIONISTA("Percussionista"), 
	SANFONEIRO("Sanfoneiro");
	
	FuncaoEnum(String descricao){
		this.descricao = descricao;
	}
	
	private String descricao;
	
	public String getDescricao() {
		return this.descricao;
	}

}
