package com.projetojpa.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projetojpa.entities.Professor;
import com.projetojpa.services.ProfessorService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/professores")
@RequiredArgsConstructor
public class ProfessorController {

	private final ProfessorService professorService;
	
	@GetMapping 
	public List<Professor> listar() {
		return professorService.listarTodosProf();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Professor> buscar(@PathVariable Long id) {
		return professorService.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}
	
	@PostMapping
	public Professor criar(@RequestBody Professor professor) {
		return professorService.salvarProf(professor);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletar(@PathVariable Long id) {
		professorService.deletar(id);
		return ResponseEntity.noContent().build();
	}
}
