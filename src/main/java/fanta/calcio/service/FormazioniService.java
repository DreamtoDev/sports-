package fanta.calcio.service;

import java.util.Calendar;
import java.util.Date;
import java.util.Optional;
import java.text.SimpleDateFormat;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import fanta.calcio.entity.Calciatore;
import fanta.calcio.entity.Formazioni;
import fanta.calcio.entity.Giornate;
import fanta.calcio.entity.Leghe;
import fanta.calcio.entity.Squadre;
import fanta.calcio.model.ControlloFormazioniResponse;
import fanta.calcio.model.GiornataModel;
import fanta.calcio.model.SemaforoFormazioni;
import fanta.calcio.repository.FormazioniRepository;

@Service
public class FormazioniService {
	
	@Autowired
    FormazioniRepository forRepository;
	
    @Autowired
    LegheService legaService;
    
    @Autowired
    CalciatoreService calciatoreService;
    
    @Autowired
    GiornateService giornateService;
	
	// CREATE 
	public Formazioni createTeam(Formazioni team) {
	    return forRepository.save(team);
	}
	
	// update 
	public Formazioni updateTeam(Formazioni team) {
	    return forRepository.save(team);
	}
	
	//invio formazione evento
	public Formazioni submitLineup(Formazioni team) {
		return forRepository.save(team);
	}
	
	//modifica formazione evento
	public Formazioni updateLineup(Formazioni team) {
		return forRepository.save(team);
	}
	
	public Formazioni loadFormazioneById(Long id) {
	    return forRepository.findByIdformazioni(id);
	}
	
	public SemaforoFormazioni semaforoCambi(Long idformazione) {
		SemaforoFormazioni sem = new SemaforoFormazioni();
		Optional<Formazioni> formaz = forRepository.findById(idformazione);
		System.out.println("****************");
		System.out.println(formaz.get().getCalciatore1().getIdcalciatore());
		sem.setIdCalciatore1(formaz.get().getCalciatore1().getIdcalciatore());
		sem.setCambio1(semaforo(formaz.get().getCalciatore1().getIdcalciatore()));
	    return sem;
	}
	
	public Boolean semaforo(Long idgiocatore) {
    	Leghe l = new Leghe();
    	l = legaService.getLegaById(1L);
    	GiornataModel gior = new GiornataModel();
    	Integer giornata = l.getGiornataCorrente() +1;
        Calciatore gioc = calciatoreService.loadCalciatoreById(idgiocatore);
		String squadra = gioc.getSquadra();
		Giornate gg = giornateService.getMachId1(giornata, squadra);
		if(gg == null) {
			gg = giornateService.getMachId2(giornata, squadra);
		}	
		Date now = new Date();
		Calendar cal1 = Calendar.getInstance();
		Calendar cal2 = Calendar.getInstance();
		Date partita = gg.getData();
		String orario = gg.getOrario();
		String[] parts = orario.split(":");
		String ora = parts[0];
		String minuti = parts[1];
        cal2.setTime(partita);
        cal2.set(Calendar.HOUR_OF_DAY,Integer.parseInt(ora));
        cal2.set(Calendar.MINUTE,Integer.parseInt(minuti));
        cal2.set(Calendar.SECOND,0);
        cal2.set(Calendar.MILLISECOND,0);
        if (cal1.after(cal2)) {
            return false;
        }
        if (cal1.before(cal2)) {
        	return true;
        }
        if (cal1.equals(cal2)) {
        	return true;
        }
		return null;
	}
	
	public ControlloFormazioniResponse controlloCambioGiocatore(Long idgiocatore) {
		ControlloFormazioniResponse controllo = new ControlloFormazioniResponse();
    	Leghe l = new Leghe();
    	l = legaService.getLegaById(1L);
    	GiornataModel gior = new GiornataModel();
    	Integer giornata = l.getGiornataCorrente() +1;
        Calciatore gioc = calciatoreService.loadCalciatoreById(idgiocatore);
		String squadra = gioc.getSquadra();
		Giornate gg = giornateService.getMachId1(giornata, squadra);
		if(gg == null) {
			gg = giornateService.getMachId2(giornata, squadra);
		}	
		Date now = new Date();
		Calendar cal1 = Calendar.getInstance();
		Calendar cal2 = Calendar.getInstance();
		Date partita = gg.getData();
		String orario = gg.getOrario();
		String[] parts = orario.split(":");
		String ora = parts[0];
		String minuti = parts[1];
        cal2.setTime(partita);
        cal2.set(Calendar.HOUR_OF_DAY,Integer.parseInt(ora));
        cal2.set(Calendar.MINUTE,Integer.parseInt(minuti));
        cal2.set(Calendar.SECOND,0);
        cal2.set(Calendar.MILLISECOND,0);
        if (cal1.after(cal2)) {
            //System.out.println("Date1 is after Date2");
            controllo.setCabable(false);
            controllo.setMessage("Il giocatore non può essere sostituito");
        }
        if (cal1.before(cal2)) {
            //System.out.println("Date1 is before Date2");
            controllo.setCabable(true);
            controllo.setMessage("Il giocatore può essere sostituito");
        }
        if (cal1.equals(cal2)) {
            //System.out.println("Date1 is equal Date2");
            controllo.setCabable(true);
            controllo.setMessage("Il giocatore può essere sostituito");
        }
	    return controllo;
	}
	
	@Transactional
	public Formazioni loadFormazioneByIdsquadre(Long idsquadre, Long idgiornate) throws UsernameNotFoundException {
		Formazioni sq = forRepository.findBySquadre_IdsquadreAndIdgiornate(idsquadre, idgiornate)
				.orElseThrow(() -> new DataAccessResourceFailureException("Team Not Found with id: " + idsquadre));
		return sq;
	}
	
	@Transactional
	public Boolean existsLineup(Squadre idsquadre, Long idgiornate) throws UsernameNotFoundException {
		Boolean exist = forRepository.existsBySquadreAndIdgiornate(idsquadre, idgiornate)
				.orElseThrow(() -> new UsernameNotFoundException("Team Not Found with id: " + idsquadre));
		return exist;
	}

}
