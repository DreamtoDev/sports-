package fanta.calcio.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import fanta.calcio.entity.Premi;

@Repository
public interface PremiRepository extends JpaRepository<Premi, Long>{
	
	List<Premi> findByIdlega(Long idlega);

}
