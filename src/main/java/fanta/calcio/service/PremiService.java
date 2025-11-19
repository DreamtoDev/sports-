package fanta.calcio.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import fanta.calcio.entity.Premi;
import fanta.calcio.repository.PremiRepository;

@Service
public class PremiService {
	
	@Autowired
    PremiRepository premiRepository;
	
	public List<Premi> getPremi(Long idlega) {
	    return premiRepository.findByIdlega(idlega);
	}

}
