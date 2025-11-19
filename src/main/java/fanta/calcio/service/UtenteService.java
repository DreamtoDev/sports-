package fanta.calcio.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import fanta.calcio.entity.Utente;
import fanta.calcio.repository.UtenteRepository;

@Service
public class UtenteService {
	
	@Autowired
    UtenteRepository utRepository;

	public Utente save(Utente u) {
		return utRepository.save(u);
	}

	@Transactional
	public Utente find(Long iduser) {
		return utRepository.findByIduser(iduser);
	}

}
