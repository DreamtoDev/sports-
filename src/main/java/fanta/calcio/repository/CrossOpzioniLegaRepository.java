package fanta.calcio.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import fanta.calcio.entity.CrossOpzioniLega;

@Repository
public interface CrossOpzioniLegaRepository extends JpaRepository<CrossOpzioniLega, Long>   {
	
	List<CrossOpzioniLega> findByIdlega(Integer idlega);
	CrossOpzioniLega findById(Integer id);

}
