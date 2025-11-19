package fanta.calcio.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import fanta.calcio.entity.LegheQuery;

@Repository
public interface LegheQueryRepository extends JpaRepository<LegheQuery, Long> {
	
	List<LegheQuery> findByIdcreatore(Long user);
	List<LegheQuery> findByUserid(Integer user);
	List<LegheQuery> findByUseridNotAndTipoAndStato(Integer user,String tipo, String stato);

}
