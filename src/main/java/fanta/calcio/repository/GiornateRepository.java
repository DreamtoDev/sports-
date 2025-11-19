package fanta.calcio.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import fanta.calcio.entity.Giornate;

@Repository
public interface GiornateRepository extends JpaRepository<Giornate, Long>  {
	
	Optional<Giornate> findByIdgiornate(Long idgiornate);
	
	Optional<Giornate> findByStatoIsNotNull();
	
	List<Giornate> findByRoundnumber(Integer rn);
	
	Giornate findByRoundnumberAndSquadra1(int rn, String squadra);
	
	Giornate findByRoundnumberAndSquadra2(int rn, String squadra);

}
