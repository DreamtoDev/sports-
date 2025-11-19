package fanta.calcio.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import fanta.calcio.entity.Voti;

@Repository
public interface VotiRepository extends JpaRepository<Voti, Long>{
	 
	List<Voti> findByRoundnumber(Long idgiornate);
	
	List<Voti> findByRoundnumberAndIdcalciatoreIn(Long idgiornate, List<Long> idcalciatore);
	
	List<Voti> findTop5ByIdcalciatore(Long idcalciatore);
}
