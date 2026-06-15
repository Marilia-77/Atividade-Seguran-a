package com.marilia.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.marilia.demo.entities.Funcionario;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {

}
