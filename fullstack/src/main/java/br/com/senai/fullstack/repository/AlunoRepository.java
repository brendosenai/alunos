package br.com.senai.fullstack.repository;

import br.com.senai.fullstack.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {

}