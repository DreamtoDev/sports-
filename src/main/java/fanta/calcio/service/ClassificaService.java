package fanta.calcio.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import fanta.calcio.converter.ClassificheConverter;
import fanta.calcio.entity.Classifica;
import fanta.calcio.entity.ClassificaGenerale;
import fanta.calcio.entity.ClassificaQuery;
import fanta.calcio.entity.Leghe;
import fanta.calcio.entity.Squadre;
import fanta.calcio.entity.Voti;
import fanta.calcio.model.ClassificaResponse;
import fanta.calcio.repository.ClassificaGeneraleRepository;
import fanta.calcio.repository.ClassificaQueryRepository;
import fanta.calcio.repository.ClassificaRepository;
import fanta.calcio.repository.LegheRepository;
import fanta.calcio.repository.SquadreRepository;
import fanta.calcio.repository.VotiRepository;

@Service
public class ClassificaService {
	
	@Autowired
    ClassificaRepository claRepository; 
	
	@Autowired
    ClassificaQueryRepository claQueryRepository; 
	
	@Autowired
    ClassificaGeneraleRepository claGenRepository; 
	
	@Autowired
    VotiRepository votiRepository;
	
	@Autowired
    SquadreRepository squadreRepository;
	
	@Autowired
    LegheService legheService;
	
	public List<ClassificaGenerale> getClassificaGenerale() {
	    return claGenRepository.findAllByOrderByPunteggioDesc();
	}
	
	public List<ClassificaQuery> getClassificaPerLeghe(Long lega) {
	    return claQueryRepository.findByIdlega(lega);
	}
	
	public List<ClassificaResponse> getClassificaPerLegheGiornate(Integer idgiornata, Long lega) {
		List<Classifica> cla = claRepository.findByIdgiornateLessThanEqualAndIdlega(idgiornata, lega);
		Leghe leghe = legheService.getLegaById(lega);
		List<Squadre> squadre = squadreRepository.findByIdlega(leghe);
	    return ClassificheConverter.fromBeanClassifica(cla, idgiornata, squadre);
	}
	
	@Transactional
	public List<Classifica> getClassificaParziale(Long idgiornata) {
		return claRepository.findByIdgiornate(idgiornata);
	}
	
	@Transactional
	public List<Voti> getVotiGiornata(Long idgiornata) {
		return votiRepository.findByRoundnumber(idgiornata);
	}
	
	@Transactional
	public List<Voti> getVotiGiornataIn(Long idgiornata, List<Long> idcalciatori) {
		return votiRepository.findByRoundnumberAndIdcalciatoreIn(idgiornata,idcalciatori);
	}
	
	@Transactional
	public List<Voti> getVotiCalciatore(Long idgiocatore) {
		return votiRepository.findTop5ByIdcalciatore(idgiocatore);
	}

}
