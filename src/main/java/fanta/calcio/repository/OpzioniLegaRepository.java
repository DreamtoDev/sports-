package fanta.calcio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import fanta.calcio.entity.OpzioniLega;

@Repository
public interface OpzioniLegaRepository extends JpaRepository<OpzioniLega, Long> {

}
