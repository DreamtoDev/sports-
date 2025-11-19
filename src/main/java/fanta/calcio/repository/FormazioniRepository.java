package fanta.calcio.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import fanta.calcio.entity.Formazioni;
import fanta.calcio.entity.Squadre;

@Repository
public interface FormazioniRepository extends JpaRepository<Formazioni, Long>   {
	
	Optional<Formazioni> findBySquadre_IdsquadreAndIdgiornate(Long squadre, Long idgiornate);
	
	Optional<Boolean> existsBySquadreAndIdgiornate(Squadre squadre, Long idgiornate);
	
	Formazioni findByIdformazioni(Long idformazione);
	
	List<Formazioni> findByIdgiornate(Long idgiornate);

}
