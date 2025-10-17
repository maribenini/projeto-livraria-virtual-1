package com.senai.livraria.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.senai.livraria.entities.Livro;
import com.senai.livraria.services.LivroService;

@RestController
@RequestMapping("/api/livros")
public class LivroController {
	@Autowired
	private LivroService service;
	
	@GetMapping
	public List<Livro> listar(){
		return service.listarTodos();
	}
	
	@GetMapping("/{id}")
	public Livro buscarPorId(@PathVariable Long id) {
		return service.buscarPorId(id);
	}
	
	@PostMapping
	public Livro cadastrar(@RequestBody Livro livro) {
		return service.salvar(livro);
	}
	
	@PutMapping("/{id}")
	public Livro atualizar(@PathVariable Long id, @RequestBody Livro livro) {
		return service.atualizar(id, livro);
	}
	
	@DeleteMapping("/{id}")
	public String deletar(@PathVariable Long id) {
		service.deletar(id);
		return "Livro com ID " + id + " foi deleteado!";
	}
}

