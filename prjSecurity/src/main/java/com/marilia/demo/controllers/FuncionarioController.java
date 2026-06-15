package com.marilia.demo.controllers;

import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.marilia.demo.entities.Funcionario;
import com.marilia.demo.services.FuncionarioService;

@RestController
@RequestMapping("/funcionarios")
public class FuncionarioController {

	private final FuncionarioService funcionarioService;
	public FuncionarioController(FuncionarioService funcionarioService) {
		this.funcionarioService=funcionarioService;
	}
	@PostMapping
	public Funcionario salvarFuncionario(@RequestBody Funcionario funcionario) {
		return funcionarioService.saveFuncionario(funcionario);
		
	}
	@GetMapping("/{id}")
	public Funcionario getFuncionarioByid(@PathVariable Long id) {
		return funcionarioService.getFuncionario(id);
		
	}
	@GetMapping
	public List<Funcionario>getAllFuncionarios(){
		return funcionarioService.getAllFuncionarios();
		
	}
	@DeleteMapping("/{id}")
	public void deleteFuncionario(@PathVariable Long id) {
		funcionarioService.deleteFuncionario(id);
	}
}
