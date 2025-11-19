package fanta.calcio.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import fanta.calcio.entity.Statistiche;

@Repository
public interface StatisticheRepository extends JpaRepository<Statistiche, Long>  {
	
	Statistiche findByPlayerkeyAndMatchid(String key, String MatchId);
	
	List<Statistiche> findByPlayerkey(String key);

}
