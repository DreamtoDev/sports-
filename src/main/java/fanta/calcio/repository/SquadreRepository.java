package fanta.calcio.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import fanta.calcio.entity.Leghe;
import fanta.calcio.entity.Squadre;
import fanta.calcio.entity.User;

@Repository
public interface SquadreRepository extends JpaRepository<Squadre, Long>  {
	
	//Optional<Squadre> findByIduserAndIdlega(Long iduser, Long idlega);
	
	List<Squadre> findByIduser(Long iduser);

	Optional<Squadre> findByIduserAndIdlega(User iduser, Leghe idlega);

	Optional<Squadre> findByIdsquadreAndIdlega(Long idsquadre, Leghe idlega);
	
	List<Squadre> findByIdlega(Leghe idlega);

}
