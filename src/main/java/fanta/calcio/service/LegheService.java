package fanta.calcio.service;

import java.util.List;
import java.util.stream.Collectors;

import fanta.calcio.model.LeagueListResponse;
import fanta.calcio.model.RequestLeghe;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import fanta.calcio.entity.CrossOpzioniLega;
import fanta.calcio.entity.Leghe;
import fanta.calcio.entity.LegheQuery;
import fanta.calcio.entity.OpzioniLega;
import fanta.calcio.entity.OpzioniLegaPersonalizzate;
import fanta.calcio.entity.Squadre;
import fanta.calcio.entity.user_leghe;
import fanta.calcio.repository.CrossLegheRepository;
import fanta.calcio.repository.CrossOpzioniLegaRepository;
import fanta.calcio.repository.LegheQueryRepository;
import fanta.calcio.repository.LegheRepository;
import fanta.calcio.repository.OpzioniLegaPersonalizzateRepository;
import fanta.calcio.repository.OpzioniLegaRepository;
import fanta.calcio.repository.SquadreRepository;

@Service
public class LegheService {
	
	@Autowired
    LegheRepository legheRepository;
	
	@Autowired
    LegheQueryRepository legheQueryRepository;
	
	@Autowired 
	SquadreRepository squadreRepository;
	
	@Autowired 
	CrossLegheRepository crossLegheRepository;
	
	@Autowired
    OpzioniLegaRepository opzioniLegheRepository;
	
	@Autowired
    OpzioniLegaPersonalizzateRepository opzioniLeghePersonalizzateRepository;
	
	@Autowired
    CrossOpzioniLegaRepository crossOpzioniLegheRepository;
	
	public List<Leghe> getLeghe() {
	    return legheRepository.findAll();
	}
	
	public List<OpzioniLega> getOpzioniLeghe() {
	    return opzioniLegheRepository.findAll();
	}
	
	public List<CrossOpzioniLega> getOpzioniLega(Integer idlega) {
	    return crossOpzioniLegheRepository.findByIdlega(idlega);
	}
	
	public CrossOpzioniLega getOpzioneLega(Integer id) {
	    return crossOpzioniLegheRepository.findById(id);
	}
	
	public OpzioniLegaPersonalizzate getOpzioneLegaPers(Long id) {
	    return opzioniLeghePersonalizzateRepository.findByIdlega(id);
	}
	
	public OpzioniLegaPersonalizzate saveOpz(OpzioniLegaPersonalizzate opz) {
	    return opzioniLeghePersonalizzateRepository.save(opz);
	}
	
	public CrossOpzioniLega saveOpzioneLega(CrossOpzioniLega crossLega) {
	    return crossOpzioniLegheRepository.save(crossLega);
	}
	
	public List<Leghe> getLeghePubbliche() {
	    return legheRepository.findByTipoAndStato("Pubblica", "OPEN");
	}
	
	public List<Leghe> getNewLeghe(Long idUser) {
	    return legheRepository.findByIdcreatore(idUser);
	}
	
	public List<LegheQuery> getLeghe(Integer idUser) {
	    return legheQueryRepository.findByUserid(idUser);
	}
	
	public List<LegheQuery> getLeghePublic(Integer idUser) {
	    return legheQueryRepository.findByUseridNotAndTipoAndStato(idUser,"Pubblica", "OPEN");
	}
	
	public Leghe getLegaById(Long idlega) {
		return legheRepository.findById(idlega).get();
	}
	
	public Leghe saveLega(Leghe lega) {
	    return legheRepository.save(lega);
	}
	
	public Leghe updateLega(Leghe lega) {
	    return legheRepository.save(lega);
	}
	
	public List<Squadre> getUserLeagues(Long iduser){
		return squadreRepository.findByIduser(iduser);
	}
	
	public user_leghe saveCross(user_leghe cross) {
	    return crossLegheRepository.save(cross);
	}

    public LeagueListResponse getLeghePubblicheSeparate() {

        List<Leghe> tutte = legheRepository.findAll()
                .stream()
                .filter(l -> ("Pubblica".equalsIgnoreCase(l.getTipo()) ||
                        "torneo".equalsIgnoreCase(l.getTipo()))
                        && "OPEN".equals(l.getStato()))
                .collect(Collectors.toList());

        List<Leghe> gratuite = tutte.stream()
                .filter(l -> l.getAmount() == null || l.getAmount() <= 0.0)
                .collect(Collectors.toList());

        List<Leghe> aPagamenti = tutte.stream()
                .filter(l -> l.getAmount() != null && l.getAmount() > 0.0)
                .collect(Collectors.toList());

        return new LeagueListResponse(gratuite, aPagamenti);
    }
}

