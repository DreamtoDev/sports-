package fanta.calcio.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import fanta.calcio.converter.StatisticheConverter;
import fanta.calcio.entity.Calciatore;
import fanta.calcio.entity.Giornate;
import fanta.calcio.entity.Statistiche;
import fanta.calcio.model.CalciatoriImport;
import fanta.calcio.model.StatisticheModel;
import fanta.calcio.repository.CalciatoreRepository;
import fanta.calcio.repository.GiornateRepository;
import fanta.calcio.repository.StatisticheRepository;

@Service
public class CalciatoreService {
	
	@Autowired
    CalciatoreRepository cRepository; 
	
	@Autowired
    StatisticheRepository sRepository; 
	
	@Autowired
    GiornateRepository gRepository; 
	
    @Autowired
    GiornateService giorService;
	
	// READ
	public List<Calciatore> getCalciatori() {
	    return cRepository.findAll();
	}
	
	public List<Calciatore> getCalciatori(String ruolo, String squadra, String anno, String nome, String valore) {
		if(!valore.equals("")) {
			return cRepository.findByNomeContainsAndAnnoAndSquadraContainsAndRuoloContainsAndValoreLessThan(nome, anno, squadra, ruolo, Integer.parseInt(valore));
		} else {
			return cRepository.findByNomeContainsAndAnnoAndSquadraContainsAndRuoloContains(nome, anno, squadra, ruolo);
		}
		
	}
	
	@Transactional
	public Calciatore loadCalciatoreById(Long idcalciatore) throws UsernameNotFoundException {
		Calciatore cal = cRepository.findByIdcalciatore(idcalciatore)
				.orElseThrow(() -> new UsernameNotFoundException("Calciatore Not Found with id: " + idcalciatore));
		return cal;
	}
	
	public void insertCalciatori(CalciatoriImport calciatori) {
		cRepository.deleteAll();
		for (int i = 0; i < calciatori.getAtalanta().size(); i++) {
			Calciatore cal = new Calciatore();
			cal.setSquadra("Atalanta");
			cal.setNome(calciatori.getAtalanta().get(i).getNome());
			cal.setValore(Integer.parseInt(calciatori.getAtalanta().get(i).getValore()));
			cal.setRuolo(calciatori.getAtalanta().get(i).getRuolo().get(0));
			cRepository.save(cal);
		}
	}
	
	public Calciatore saveCalciatore(Calciatore cal) {
	    return cRepository.save(cal);
	}
	
	public StatisticheModel getStatische(String key) {
	    return StatisticheConverter.fromListToStatistiche(sRepository.findByPlayerkey(key));
	}
	
	public StatisticheModel getStatischeMedia(String key) {
	    return StatisticheConverter.fromListToStatisticheMedia(sRepository.findByPlayerkey(key));
	}
	
	public Statistiche getStatischeGiornata(String key, Integer giornnata) {
		List<Giornate> giorn = gRepository.findByRoundnumber(giornnata);
		List<String> supplierNames = Arrays.asList("400493", "400500", "400501");
		Calciatore cal = cRepository.findByIdapi(key);
		String matchid = getMachId(cal, giornnata);
	    return sRepository.findByPlayerkeyAndMatchid(key, matchid);
	}
	
	public String getMachId(Calciatore cal, int rn) {
		String squadtra = cal.getSquadra();
		Giornate gior = giorService.getMachId1(rn, squadtra);
		if(gior == null) {
			gior = giorService.getMachId2(rn, squadtra);
		}
		return gior.getMatch_id();
	}

}
