package com.example.blogpessoal.model;

//Importa a classe LocalDateTime para trabalhar com data e hora
import java.time.LocalDateTime;

//Importa a anotação do Hibernate que atualiza automaticamente a data
import org.hibernate.annotations.UpdateTimestamp;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

//Importações das anotações do Jakarta Persistence (JPA)
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
//Importações das validações 
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

//=======================================================
//ANOTAÇÕES:
//As anotações servem para definir comportamentos na classe,
//nos atributos e no banco de dados.
//=======================================================

@Entity  //Definindo a classe postagem vai se tornar uma tabela
@Table(name = "tb_postagens") // Definir o nome da tabela seguindo a nossa nomenclatura
public class Postagem {

	@Id // Define a chave primaria
	@GeneratedValue(strategy = GenerationType.IDENTITY) // Define que o campo é preenchido pelo banco de dados
	private Long id; //bigint 	// id bigint PRIMARY KEY AUTO_INCREMENT TIPO ISSO
		
	@NotBlank(message = "O atributo título é obrigatório!") // Tipo not null
	@Size(min = 5, max = 100, message = "O atributo título deve ter no minimo 5 e no máximo 100 caracteres.")
	private String titulo; //Titulo varchar (100) NOT NULL 
	
	@NotBlank(message = "O atributo texto é obrigatório!")
	@Size(min = 10, max = 1000, message = "O atributo texto deve ter no minimo 10 e no máximo 1000 caracteres.")
	private String texto;
	
	@UpdateTimestamp //BD preenche esse campo e o atualiza
	private LocalDateTime data;
	
	@ManyToOne
	@JsonIgnoreProperties("postagem")
	private Tema tema;
	
	@ManyToOne
	@JsonIgnoreProperties("postagem")
	private Usuario usuario;
	
	// =======================================================
	// GETTERS E SETTERS
	// =======================================================
	// Métodos responsáveis por acessar e alterar os atributos
	// da classe.
	// Getter = retorna valor
	// Setter = altera valor


	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getTexto() {
		return texto;
	}

	public void setTexto(String texto) {
		this.texto = texto;
	}

	public LocalDateTime getData() {
		return data;
	}
	

	public Tema getTema() {
		return tema;
	}

	public void setTema(Tema tema) {
		this.tema = tema;
	}

	public void setData(LocalDateTime data) {
		this.data = data;
	}
	
	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}
	
	
}
