package com.marilia.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.marilia.demo.entities.Funcionario;
import com.marilia.demo.entities.Setor;
import com.marilia.demo.repositories.FuncionarioRepository;
import com.marilia.demo.repositories.SetorRepository;

@Service
public class FuncionarioService {
private final FuncionarioRepository funcionarioRepository;

private final SetorRepository setorRepository;

@Autowired
public FuncionarioService( FuncionarioRepository funcionarioRepository,
		SetorRepository setorRepository) {
	this.funcionarioRepository = funcionarioRepository;
	this.setorRepository= setorRepository;
	
}

public Funcionario saveFuncionario(Funcionario funcionario) {
	Long setorId = funcionario.getSetor().getId();
	
	Setor setor = setorRepository.findById(setorId).orElseThrow(() -> new RuntimeException("setor não encontrado"));
	
	funcionario.setSetor(setor);
	
	return funcionarioRepository.save(funcionario);
	
}
public Funcionario getFuncionario(Long id) {
	return funcionarioRepository.findById(id).orElse(null);
}
public List<Funcionario> getAllFuncionarios(){
	return funcionarioRepository.findAll();
}
public void deleteFuncionario (Long id) {
	funcionarioRepository.deleteById(id);
}
}
