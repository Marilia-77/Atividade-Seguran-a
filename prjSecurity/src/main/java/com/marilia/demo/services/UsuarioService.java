package com.marilia.demo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.marilia.demo.dto.UsuarioDTO;
import com.marilia.demo.entities.Usuario;
import com.marilia.demo.repositories.UsuarioRepository;

@Service
public class UsuarioService {

	private final UsuarioRepository usuarioRespository;

	private final PasswordEncoder passwordEncoder;

	@Autowired
	public UsuarioService(UsuarioRepository usuarioRespository, PasswordEncoder passwordEncoder) {

		this.usuarioRespository = usuarioRespository;
		this.passwordEncoder = passwordEncoder;
	}

	public Usuario salvar(UsuarioDTO dto) {

		Usuario usuario = new Usuario();
		usuario.setUsername(dto.getUsername());
		usuario.setPassword(passwordEncoder.encode(dto.getPassword()));
		usuario.setRole(dto.getRole());

		return usuarioRespository.save(usuario);

	}

}
