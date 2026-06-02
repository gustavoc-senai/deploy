package com.projetojpa.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projetojpa.entities.Professor;
import com.projetojpa.repositories.ProfessorRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProfessorService {
	
	private final ProfessorRepository professorRepository;
	
	public List<Professor> listarTodosProf() {
		return professorRepository.findAll();
	}
	
	public Optional<Professor> buscarPorId(Long id) {
		return professorRepository.findById(id);
	}
	
	public Professor salvarProf(Professor professor) {
		return professorRepository.save(professor);
	}
	
	public void deletar(Long id) {
		professorRepository.deleteById(id);
	}
}
