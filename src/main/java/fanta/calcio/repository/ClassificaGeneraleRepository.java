package fanta.calcio.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import fanta.calcio.entity.ClassificaGenerale;
import fanta.calcio.entity.Squadre;


@Repository
public interface ClassificaGeneraleRepository extends JpaRepository<ClassificaGenerale, Long>  {

	List<ClassificaGenerale> findAllByOrderByPunteggioDesc();
	
	ClassificaGenerale findBySquadre(Squadre squadre);

}
