package fanta.calcio.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import fanta.calcio.entity.Giornate;
import fanta.calcio.repository.GiornateRepository;

@Service
public class GiornateService {
	
	@Autowired
    GiornateRepository giorRepository; 
	
	public List<Giornate> getGiornate() {
	    return giorRepository.findAll();
	}
	
	public List<Giornate> getGiornateDis() {
	    return giorRepository.findAll();
	}
	
	public Giornate getMachId1(int rn, String squadra) {
	    return giorRepository.findByRoundnumberAndSquadra1(rn, squadra);
	}
	
	public Giornate getMachId2(int rn, String squadra) {
	    return giorRepository.findByRoundnumberAndSquadra2(rn, squadra);
	}
	
	public List<Giornate> getGiornateRN(Integer rn) {
	    return giorRepository.findByRoundnumber(rn);
	}
	
	@Transactional
	public Giornate loadGiornataById(Long idgiornata) throws UsernameNotFoundException {
		Giornate gior = giorRepository.findByIdgiornate(idgiornata)
				.orElseThrow(() -> new UsernameNotFoundException("Giornata Not Found with id: " + idgiornata));
		return gior;
	}
	
	public Giornate saveGiornate(Giornate gior) {
	    return giorRepository.save(gior);
	}

}
