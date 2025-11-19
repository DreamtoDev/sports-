package fanta.calcio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import fanta.calcio.entity.VotiFormazioni;

@Repository
public interface VotiFormazioniRepository extends JpaRepository<VotiFormazioni, Long> {
	
	VotiFormazioni findByFormazione(long idformazione);
	
	VotiFormazioni findByFormazioneAndGiornata(long idformazione, Integer giornata);

}
