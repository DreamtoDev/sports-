package fanta.calcio.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import fanta.calcio.entity.Classifica;
import fanta.calcio.entity.Leghe;
import fanta.calcio.entity.Squadre;

@Repository
public interface ClassificaRepository extends JpaRepository<Classifica, Long>   {
	
	List<Classifica> findByIdgiornate(Long idgiornate);
	Classifica findByIdgiornateAndSquadre(Integer idgiornate, Squadre squadre);
	List<Classifica> findByIdgiornateLessThanEqualAndIdlega(Integer idgiornate, Long idlega);
}
