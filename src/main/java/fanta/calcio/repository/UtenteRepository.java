package fanta.calcio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import fanta.calcio.entity.Utente;

public interface UtenteRepository extends JpaRepository<Utente, Long> {

	Utente findByIduser(Long iduser);
	    
}
