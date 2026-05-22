package com.example.blogpessoal.repository;
//Importa o JpaRepository do Spring Data JPA

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.repository.query.Param;

//Define esta interface como um repositório do Spring
import org.springframework.stereotype.Repository;
//Importa a classe Postagem
import com.example.blogpessoal.model.Postagem;

//=======================================================
//@Repository
//Indica que esta interface será responsável pelo acesso
//aos dados do banco de dados.
//=======================================================

@Repository

//=======================================================
//INTERFACE PostagemRepository
//=======================================================
//
//JpaRepository<Postagem, Long>
//
//Postagem -> Classe/Entidade que será manipulada
//Long -> Tipo da chave primária (id)
//
//O JpaRepository já fornece métodos prontos como:
//
//save() -> salvar
//findAll() -> listar tudo
//findById() -> buscar por id
//deleteById() -> deletar por id


public interface PostagemRepository extends JpaRepository<Postagem, Long>{

	public List<Postagem> findAllByTituloContainingIgnoreCase(String titulo);

}
//Acima podem ser criadas consultas personalizadas.
		// Exemplo:
		//
		// List<Postagem> findAllByTituloContainingIgnoreCase(String titulo);
