package fanta.calcio.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import fanta.calcio.entity.Calciatore;

@Repository
public interface CalciatoreRepository extends JpaRepository<Calciatore, Long> {
	
	Optional<Calciatore> findByIdcalciatore(Long idcalciatore);
	
	Calciatore findByIdapi(String idapi);
	
	List<Calciatore> findByRuoloOrSquadra(String ruolo, String squadra);

	List<Calciatore> findByRuoloOrSquadraOrAnno(String ruolo, String squadra, String anno);
	
	List<Calciatore> findByRuoloAndAnno(String ruolo, String anno);
	
	List<Calciatore> findBySquadraAndAnno(String squadra, String anno);
	
	List<Calciatore> findByNomeContainsAndAnno(String nome, String anno);
	
	List<Calciatore> findByRuoloAndSquadraAndAnno(String ruolo, String squadra, String anno);

	List<Calciatore> findByRuoloAndAnnoAndValoreLessThan(String ruolo, String anno, int valore);

	List<Calciatore> findByRuoloAndAnnoAndSquadra(String ruolo, String anno, String squadra);

	List<Calciatore> findByRuoloAndAnnoAndValoreLessThanAndSquadra(String ruolo, String anno, int valore, String squadra);
	
	//completo
	List<Calciatore> findByNomeContainsAndAnnoAndSquadraContainsAndRuoloContainsAndValoreLessThan(String nome, String anno, String squadra, String ruolo, int valore);

	List<Calciatore> findByNomeContainsAndAnnoAndSquadraContainsAndRuoloContains(String nome, String anno, String squadra, String ruolo);
}
