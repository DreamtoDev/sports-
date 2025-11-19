package fanta.calcio.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import fanta.calcio.entity.Leghe;
import fanta.calcio.entity.User;

@Repository
public interface LegheRepository extends JpaRepository<Leghe, Long> {
	
	Optional<Leghe> findById(Long idlega);
	List<Leghe> findByIdcreatore(Long user);
	List<Leghe> findByTipoAndStato(String tipo, String stato);
}
