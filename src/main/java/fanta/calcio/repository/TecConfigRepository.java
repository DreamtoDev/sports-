package fanta.calcio.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import fanta.calcio.entity.TecConfig;

@Repository
public interface TecConfigRepository extends JpaRepository<TecConfig, Long>   {
	
	Optional<TecConfig> findByKey(String key);

}
