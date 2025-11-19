package fanta.calcio.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import fanta.calcio.entity.ClassificaQuery;

@Repository
public interface ClassificaQueryRepository extends JpaRepository<ClassificaQuery, Long>  {
	
	List<ClassificaQuery> findByIdlega(Long lega);

}
