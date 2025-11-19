package fanta.calcio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import fanta.calcio.entity.OpzioniLegaPersonalizzate;

@Repository
public interface OpzioniLegaPersonalizzateRepository extends JpaRepository<OpzioniLegaPersonalizzate, Long> {
	
	OpzioniLegaPersonalizzate findByIdlega(Long idlega);

}
