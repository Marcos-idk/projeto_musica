package br.com.fatecmaua.projeto_musica.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "musica")
public class Musica {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@ManyToOne
	@JoinColumn(name = "fk_artista")
	private Artista artista;
	@Column(name = "titulo")
	private String titulo;
	private LocalDate data_lancamento;
	private Double duracao;
	@Enumerated(EnumType.STRING)
	private GeneroEnum genero;
	
	public void transferirMusica(Musica musica) {
		this.artista = musica.getArtista();
		this.titulo = musica.getTitulo();
		this.data_lancamento = musica.getData_lancamento();
		this.duracao = musica.getDuracao();
		this.genero = musica.getGenero();
	}

	public Musica() {

	}

	public Musica(Long id, Artista artista, String titulo, LocalDate data_lancamento, Double duracao,
			GeneroEnum genero) {
		super();
		this.id = id;
		this.artista = artista;
		this.titulo = titulo;
		this.data_lancamento = data_lancamento;
		this.duracao = duracao;
		this.genero = genero;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Artista getArtista() {
		return artista;
	}

	public void setArtista(Artista artista) {
		this.artista = artista;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public LocalDate getData_lancamento() {
		return data_lancamento;
	}

	public void setData_lancamento(LocalDate data_lancamento) {
		this.data_lancamento = data_lancamento;
	}

	public Double getDuracao() {
		return duracao;
	}

	public void setDuracao(Double duracao) {
		this.duracao = duracao;
	}

	public GeneroEnum getGenero() {
		return genero;
	}

	public void setGenero(GeneroEnum genero) {
		this.genero = genero;
	}

}
