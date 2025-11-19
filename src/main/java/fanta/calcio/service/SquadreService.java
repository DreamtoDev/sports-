package fanta.calcio.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import fanta.calcio.entity.Leghe;
import fanta.calcio.entity.Squadre;
import fanta.calcio.entity.User;
import fanta.calcio.repository.SquadreRepository;

@Service
public class SquadreService {
	
	@Autowired
    SquadreRepository sqRepository; 
	
	@Autowired
    UserService userService; 
	
	// CREATE 
	public Squadre createTeam(Squadre team) {
	    return sqRepository.save(team);
	}
	
	// CREATE 
	public Squadre updateTeam(Squadre team) {
	    return sqRepository.save(team);
	}

	@Transactional
	public Squadre loadSquadraByIduserAndIdLega(Long iduser, Leghe idlega) throws UsernameNotFoundException {
		Optional<User> utente = userService.getById(iduser);
		Squadre sq = sqRepository.findByIduserAndIdlega(utente.get(), idlega)
				.orElseThrow(() -> new UsernameNotFoundException("Team Not Found with id: " + iduser));
		return sq;
	}

	@Transactional
	public Squadre loadSquadraByIdSquadreAndIdLega(Long idsquadre, Leghe idlega) {
		Squadre sq = sqRepository.findByIdsquadreAndIdlega(idsquadre, idlega)
				.orElseThrow(() -> new UsernameNotFoundException("Team Not Found"));
		return sq;
	}

}
