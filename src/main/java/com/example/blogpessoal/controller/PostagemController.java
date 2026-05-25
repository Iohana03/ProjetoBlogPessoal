package com.example.blogpessoal.controller;

//Importa a classe List para trabalhar com listas
import java.util.List;

import java.util.Optional;

//Importa a anotação de injeção de dependência
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
//Importa a classe ResponseEntity para retornar respostas HTTP
import org.springframework.http.ResponseEntity;
//Importa as anotações utilizadas no Controller
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
//Importa a classe Postagem
import com.example.blogpessoal.model.Postagem;
//Importa o Repository responsável pelo banco
import com.example.blogpessoal.repository.PostagemRepository;
import com.example.blogpessoal.repository.TemaRepository;


import jakarta.validation.Valid;

//=======================================================
//ANOTAÇÕES:
//As anotações alteram ou definem comportamentos da classe
//e dos métodos.
//=======================================================

//=======================================================
//@RestController
//Define que esta classe será um Controller REST.
//
//Ela será responsável por:
//- receber requisições HTTP
//- processar dados
//- retornar respostas em JSON
//=======================================================

@RestController

//=======================================================
//@RequestMapping("/postagem")
//Define a rota principal do controller.
//
//Tudo que existir nesta classe começará com:
///postagem
//
//Exemplo:
//http://localhost:8080/postagem
//=======================================================

@RequestMapping("/postagem")

//=======================================================
//@CrossOrigin
//Libera acesso da API para qualquer origem.
//
//origins = "*" -> aceita qualquer endereço
//allowedHeaders = "*" -> aceita qualquer cabeçalho
//
//Muito usado para permitir conexão do Front-end
//com o Back-end.
//======================================================
@CrossOrigin(origins = "*", allowedHeaders = "*")

public class PostagemController {

	// =======================================================
	// @Autowired
	// Faz a injeção de dependência automaticamente.
	//
	// O Spring cria um objeto do PostagemRepository
	// sem precisar usar new.
	// =======================================================

	@Autowired
	private PostagemRepository postagemRepository;
	
	@Autowired
	private TemaRepository temaRepository;

	// =======================================================
	// @GetMapping
	// Define um endpoint do tipo GET.
	//
	// GET = buscar/listar informações
	//
	// Como não foi passado nenhum caminho:
	// a rota será apenas:
	//
	// /postagem
	// =======================================================
	
	@GetMapping
	public ResponseEntity<List<Postagem>> getAll() {

		// ===================================================
		// ResponseEntity.ok()
		// Retorna:
		// Status HTTP 200 (OK)
		//
		// postagemRepository.findAll()
		// Busca todas as postagens no banco
		// ===================================================

		return ResponseEntity.ok(postagemRepository.findAll());
	}

	@GetMapping("/{id}")

	public ResponseEntity<Postagem> getbyId(@PathVariable Long id){

		return postagemRepository.findById(id).map(resposta -> ResponseEntity.ok(resposta))
				.orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());

	}

	@GetMapping("/titulo/{titulo}")
	public ResponseEntity<List<Postagem>> getByTitulo(@PathVariable String titulo){

		return ResponseEntity.ok(
				postagemRepository.findAllByTituloContainingIgnoreCase(titulo));

	}
	

	@PostMapping
	public ResponseEntity<Postagem> post(@Valid @RequestBody Postagem postagem) {

		if (temaRepository.existsById(postagem.getTema().getId())) {
			
			postagem.setId(null);

			return ResponseEntity.status(HttpStatus.CREATED).body(postagemRepository.save(postagem));
		}

		throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Tema não existe!", null);
	}

	@PutMapping
	public ResponseEntity<Postagem> put(@Valid @RequestBody Postagem postagem) {

		if (postagemRepository.existsById(postagem.getId())) {

			if (temaRepository.existsById(postagem.getTema().getId()))
				return ResponseEntity.status(HttpStatus.OK).body(postagemRepository.save(postagem));

			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Tema não existe!", null);

		}

		return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
	}
	
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		Optional<Postagem> postagem = postagemRepository.findById(id);
		
		if(postagem.isEmpty())
			throw new ResponseStatusException(HttpStatus.NOT_FOUND);
		
		postagemRepository.deleteById(id);				
	}
	
	}
	
