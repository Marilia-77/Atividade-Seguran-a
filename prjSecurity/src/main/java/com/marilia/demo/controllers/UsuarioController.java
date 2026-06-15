package com.marilia.demo.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.marilia.demo.dto.UsuarioDTO;
import com.marilia.demo.entities.Usuario;
import com.marilia.demo.services.UsuarioService;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
	
	private final UsuarioService usuarioService;
	
	public UsuarioController(UsuarioService usuarioService) {
		this.usuarioService = usuarioService;
	}
	
	@PostMapping
	public Usuario criarUsuario(@RequestBody UsuarioDTO dto) {
		return usuarioService.salvar(dto);
		
	}
}
