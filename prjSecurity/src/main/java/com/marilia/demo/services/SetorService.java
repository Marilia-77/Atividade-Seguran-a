package com.marilia.demo.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.marilia.demo.entities.Setor;
import com.marilia.demo.repositories.SetorRepository;

@Service
public class SetorService {

	private final SetorRepository setorRepository;
	
	public SetorService (SetorRepository setorRepository) {
		
		this.setorRepository = setorRepository;
	}
	public Setor saveSetor(Setor setor){
		return setorRepository.save(setor);
}
	public Setor getSetorById(Long id) {
		return setorRepository.findById(id).orElse(null);
	}
	public List<Setor> getAllSetores(){
		return setorRepository.findAll();
	}
	
	public void deleteSetor(Long id){
		setorRepository.deleteById(id);
	}
}