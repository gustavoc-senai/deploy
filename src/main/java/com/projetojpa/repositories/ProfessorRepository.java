package com.projetojpa.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetojpa.entities.Professor;

public interface ProfessorRepository extends JpaRepository <Professor, Long>{

}
