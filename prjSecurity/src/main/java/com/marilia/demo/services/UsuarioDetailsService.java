package com.marilia.demo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.marilia.demo.entities.Usuario;
import com.marilia.demo.repositories.UsuarioRepository;

@Service
public class UsuarioDetailsService  implements UserDetailsService{

	private final UsuarioRepository usuarioRepository ;
	
	@Autowired
	public UsuarioDetailsService (UsuarioRepository usuarioRepository) {
		this.usuarioRepository = usuarioRepository;
		
	}
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{
		Usuario usuario = usuarioRepository.findByUsername(username).orElseThrow(()-> 
		new UsernameNotFoundException("Usuario não encontrado"));
		
		return User.builder()
				.username(usuario.getUsername())
				.password(usuario.getPassword())
				.roles(usuario.getRole())
				.build();
		
	}
	
	
}