package fanta.calcio.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import fanta.calcio.entity.Leghe;
import fanta.calcio.entity.Squadre;
import fanta.calcio.entity.Formazioni;
import fanta.calcio.model.ControlloFormazioniResponse;
import fanta.calcio.model.GiornataModel;
import fanta.calcio.model.MessageResponse;
import fanta.calcio.model.SemaforoFormazioni;
import fanta.calcio.model.SubmitEventLineup;
import fanta.calcio.service.CalciatoreService;
import fanta.calcio.service.FormazioniService;
import fanta.calcio.service.LegheService;
import fanta.calcio.service.SquadreService;
import fanta.calcio.service.VotiService;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/formazioni")
public class FormazioniController {
	
    @Autowired
    FormazioniService forService;
    
    @Autowired
    CalciatoreService calService;
    
    @Autowired
    SquadreService squadService;
    
    @Autowired
    LegheService legaService;
    
    @Autowired
    VotiService votiService;
    
    @RequestMapping(value="/prossimagiornata", method=RequestMethod.GET)
    public GiornataModel getGiornata() {
    	Leghe l = new Leghe();
    	l = legaService.getLegaById(1L);
    	GiornataModel gior = new GiornataModel();
    	gior.setnGiornata(l.getGiornataCorrente() +1);
    	return gior;
    }
    
    @RequestMapping(value="/crea", method=RequestMethod.POST)
    public ResponseEntity<?> creaFormazione(@RequestBody Formazioni team) {
    	//solo una squadra
    	forService.createTeam(team);
    	return ResponseEntity.ok(new MessageResponse("Squadra creata con successo!"));
    }
    
    @RequestMapping(value="/modifica", method=RequestMethod.POST)
    public ResponseEntity<?> modificaFormazione(@RequestBody Formazioni team) {
    	forService.updateTeam(team);
    	return ResponseEntity.ok(new MessageResponse("Squadra modificata con successo!"));
    }
    
    @RequestMapping(value="/votiformazioni", method=RequestMethod.GET)
    public ResponseEntity<?> getVoti(
    		@RequestParam("idformazione") Long idformazione) {
    	return ResponseEntity.ok(votiService.getVoti(idformazione));
    }
    
    @RequestMapping(value="/cerca", method=RequestMethod.GET)
    public ResponseEntity<?> readSquadreUtente(
    		@RequestParam("idsquadre") Long idsquadre,
    		@RequestParam("idgiornate") Long idgiornate) {
    	return ResponseEntity.ok(forService.loadFormazioneByIdsquadre(idsquadre, idgiornate));
    }
    
    @RequestMapping(value="/submitEventLineup", method=RequestMethod.POST)
    public ResponseEntity<?> submitEventLineup(
    		@RequestBody SubmitEventLineup lineup,
    		@RequestParam("idlega") Long idlega
    	) {
    	Formazioni team = new Formazioni();
    	team.setSquadre(squadService.loadSquadraByIduserAndIdLega(lineup.getIduser(), legaService.getLegaById(idlega)));
    	team.setCalciatore1(calService.loadCalciatoreById(lineup.getIdcalciatore1()));
    	team.setCalciatore2(calService.loadCalciatoreById(lineup.getIdcalciatore2()));
    	team.setCalciatore3(calService.loadCalciatoreById(lineup.getIdcalciatore3()));
    	team.setCalciatore4(calService.loadCalciatoreById(lineup.getIdcalciatore4()));
    	team.setCalciatore5(calService.loadCalciatoreById(lineup.getIdcalciatore5()));
    	team.setCalciatore6(calService.loadCalciatoreById(lineup.getIdcalciatore6()));
    	team.setCalciatore7(calService.loadCalciatoreById(lineup.getIdcalciatore7()));
    	team.setCalciatore8(calService.loadCalciatoreById(lineup.getIdcalciatore8()));
    	team.setCalciatore9(calService.loadCalciatoreById(lineup.getIdcalciatore9()));
    	team.setCalciatore10(calService.loadCalciatoreById(lineup.getIdcalciatore10()));
    	team.setCalciatore11(calService.loadCalciatoreById(lineup.getIdcalciatore11()));
    	team.setIdpanchina1(calService.loadCalciatoreById(lineup.getIdpanchina1()));
    	team.setIdpanchina2(calService.loadCalciatoreById(lineup.getIdpanchina2()));
    	team.setIdpanchina3(calService.loadCalciatoreById(lineup.getIdpanchina3()));
    	team.setIdpanchina4(calService.loadCalciatoreById(lineup.getIdpanchina4()));
    	team.setIdpanchina5(calService.loadCalciatoreById(lineup.getIdpanchina5()));
    	team.setIdpanchina6(calService.loadCalciatoreById(lineup.getIdpanchina6()));
    	team.setIdpanchina7(calService.loadCalciatoreById(lineup.getIdpanchina7()));
    	team.setIdpanchina8(calService.loadCalciatoreById(lineup.getIdpanchina8()));
    	team.setIdgiornate(lineup.getIdgiornate());
    	team.setIdcapitano(calService.loadCalciatoreById(lineup.getIdcapitano()));
    	team.setModulo(lineup.getModulo());
    	team.setCambi(3);
    	forService.submitLineup(team);
    	return ResponseEntity.ok(new MessageResponse("Formazione inviata con successo!"));
    }
    
    @RequestMapping(value="/updateEventLineup", method=RequestMethod.POST)
    public ResponseEntity<?> updateEventLineup(
    		@RequestBody SubmitEventLineup lineup,
    		@RequestParam("idlega") Long idlega
    	) {
    	//mettere controllo 
    	Formazioni team = new Formazioni();
    	team.setIdformazioni(lineup.getIdformazione());
    	team.setSquadre(squadService.loadSquadraByIduserAndIdLega(lineup.getIduser(), legaService.getLegaById(idlega)));
    	team.setCalciatore1(calService.loadCalciatoreById(lineup.getIdcalciatore1()));
    	team.setCalciatore2(calService.loadCalciatoreById(lineup.getIdcalciatore2()));
    	team.setCalciatore3(calService.loadCalciatoreById(lineup.getIdcalciatore3()));
    	team.setCalciatore4(calService.loadCalciatoreById(lineup.getIdcalciatore4()));
    	team.setCalciatore5(calService.loadCalciatoreById(lineup.getIdcalciatore5()));
    	team.setCalciatore6(calService.loadCalciatoreById(lineup.getIdcalciatore6()));
    	team.setCalciatore7(calService.loadCalciatoreById(lineup.getIdcalciatore7()));
    	team.setCalciatore8(calService.loadCalciatoreById(lineup.getIdcalciatore8()));
    	team.setCalciatore9(calService.loadCalciatoreById(lineup.getIdcalciatore9()));
    	team.setCalciatore10(calService.loadCalciatoreById(lineup.getIdcalciatore10()));
    	team.setCalciatore11(calService.loadCalciatoreById(lineup.getIdcalciatore11()));
    	team.setIdpanchina1(calService.loadCalciatoreById(lineup.getIdpanchina1()));
    	team.setIdpanchina2(calService.loadCalciatoreById(lineup.getIdpanchina2()));
    	team.setIdpanchina3(calService.loadCalciatoreById(lineup.getIdpanchina3()));
    	team.setIdpanchina4(calService.loadCalciatoreById(lineup.getIdpanchina4()));
    	team.setIdpanchina5(calService.loadCalciatoreById(lineup.getIdpanchina5()));
    	team.setIdpanchina6(calService.loadCalciatoreById(lineup.getIdpanchina6()));
    	team.setIdpanchina7(calService.loadCalciatoreById(lineup.getIdpanchina7()));
    	team.setIdpanchina8(calService.loadCalciatoreById(lineup.getIdpanchina8()));
    	team.setIdgiornate(lineup.getIdgiornate());
    	team.setIdcapitano(calService.loadCalciatoreById(lineup.getIdcapitano()));
    	team.setModulo(lineup.getModulo());
    	team.setCambi(lineup.getCambi());
    	forService.updateLineup(team);
    	return ResponseEntity.ok(new MessageResponse("Formazione inviata con successo!"));
    }
    
    @RequestMapping(value="/exists", method=RequestMethod.GET)
    public ResponseEntity<?> existsLineup(
    		@RequestParam("idsquadra") Long idsquadra,
    		@RequestParam("idgiornate") Long idgiornate) {
    	Leghe lg = legaService.getLegaById(1L);
    	Squadre sq = squadService.loadSquadraByIdSquadreAndIdLega(idsquadra, lg);
    	return ResponseEntity.ok(forService.existsLineup(sq, idgiornate));
    }
    
	@GetMapping(value="/controllocambi")
	public ControlloFormazioniResponse controlloCambi(@RequestParam("idgiocatore") Long idgiocatore) {
        
    return forService.controlloCambioGiocatore(idgiocatore);
	}
	
	@GetMapping(value="/semaforocambi")
	public SemaforoFormazioni semaforoCambi(@RequestParam("idformazione") Long idformazione) {
        
    return forService.semaforoCambi(idformazione);
	}

}
