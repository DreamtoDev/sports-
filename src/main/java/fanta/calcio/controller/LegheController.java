package fanta.calcio.controller;

import java.util.ArrayList;
import java.util.List;

import fanta.calcio.model.LeagueListResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import fanta.calcio.converter.LegheConverter;
import fanta.calcio.entity.CrossOpzioniLega;
import fanta.calcio.entity.Leghe;
import fanta.calcio.entity.LegheQuery;
import fanta.calcio.entity.OpzioniLega;
import fanta.calcio.entity.OpzioniLegaPersonalizzate;
import fanta.calcio.entity.user_leghe;
import fanta.calcio.model.MessageResponse;
import fanta.calcio.model.RequestLeghe;
import fanta.calcio.repository.UserRepository;
import fanta.calcio.service.LegheService;
import fanta.calcio.utility.Utility;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/leghe")
public class LegheController {
	
    @Autowired
    LegheService legheService;
    
	@Autowired
	UserRepository userRepository;
    
    @RequestMapping(value="/lista", method=RequestMethod.GET)
    public List<Leghe> getLista() {
        return legheService.getLeghe();
    }
    
    @RequestMapping(value="/listaPubbliche", method=RequestMethod.GET)
    public List<Leghe> getPubbliche() {
        return legheService.getLeghePubbliche();
    }
    
    @RequestMapping(value="/listaOpzioniPossibili", method=RequestMethod.GET)
    public List<OpzioniLega> getOpzioniPossibili() {
        return legheService.getOpzioniLeghe();
    }
    
    @RequestMapping(value="/listaOpzioniLega", method=RequestMethod.GET)
    public List<CrossOpzioniLega> getOpzioniLega(@RequestParam("idlega") Integer idlega) {
        return legheService.getOpzioniLega(idlega);
    }
    
    @RequestMapping(value="/listaOpzioniLegaPers", method=RequestMethod.GET)
    public OpzioniLegaPersonalizzate getOpzioniLegaPers(@RequestParam("idlega") Long idlega) {
        return legheService.getOpzioneLegaPers(idlega);
    }
    
    @RequestMapping(value = "/opzionilegapers/save", method=RequestMethod.POST)
	public String saveOpzionepers(@RequestBody OpzioniLegaPersonalizzate request) {
		String response = "ok";
        legheService.saveOpz(request);
		return response;
	}
    
    @RequestMapping(value = "/opzionilega/modify", method=RequestMethod.POST)
	public String modifyOpzione(@RequestBody CrossOpzioniLega request) {
		String response = "ok";
		CrossOpzioniLega entity = legheService.getOpzioneLega(request.getId().intValue());
		entity.setValore(request.getValore());
        legheService.saveOpzioneLega(entity);
		return response;
	}
    
    @RequestMapping(value = "/opzionilega/save", method=RequestMethod.POST)
	public String saveOpzione(@RequestBody CrossOpzioniLega request) {
		String response = "ok";
		CrossOpzioniLega entity = new CrossOpzioniLega();
		entity.setIdlega(request.getIdlega());
		entity.setIdopzione(request.getIdopzione());
		entity.setValore(request.getValore());
        legheService.saveOpzioneLega(entity);
		return response;
	}
    
    @RequestMapping(value="/crea", method=RequestMethod.POST)
    public ResponseEntity<?> crealega(@RequestBody RequestLeghe req) {
    	Leghe lega = new Leghe();
        lega.setDurata(req.getDurata());
        lega.setIdcreatore(req.getIdcreatore());
        lega.setName(req.getName());
        lega.setNumgiocatori(req.getNumgiocatori());
        lega.setTipo(req.getTipo());
        lega.setStato("OPEN");
        lega.setPartecipanti(1);
    	lega = legheService.saveLega(lega);
        lega.setAmount(req.getAmount());
    	user_leghe us = new user_leghe(req.getIdcreatore().intValue(), lega.getId().intValue());
    	legheService.saveCross(us);
    	return ResponseEntity.ok(new MessageResponse("Lega creata con successo!"));
    }
    
    @RequestMapping(value="/modifica", method=RequestMethod.POST)
    public ResponseEntity<?> modificalega(@RequestBody RequestLeghe req) {
    	Leghe lega = new Leghe();
    	lega.setId(req.getId());
        lega.setDurata(req.getDurata());
        lega.setIdcreatore(req.getIdcreatore());
        lega.setName(req.getName());
        lega.setNumgiocatori(req.getNumgiocatori());
        lega.setTipo(req.getTipo());
        lega.setStato(req.getStato());
        lega.setPartecipanti(req.getPartecipanti());
    	legheService.saveLega(lega);
    	return ResponseEntity.ok(new MessageResponse("Lega modificata con successo!"));
    }
    
    @RequestMapping(value="/partecipa", method=RequestMethod.POST)
    public ResponseEntity<?> partecipa(@RequestParam("idlega") Long idlega,
    		@RequestParam("iduser") Integer iduser) {
    	Leghe lega = legheService.getLegaById(idlega);
    	lega.setPartecipanti(lega.getPartecipanti()+1);
    	legheService.saveLega(lega);
    	user_leghe us = new user_leghe(iduser, idlega.intValue());
    	legheService.saveCross(us);
    	return ResponseEntity.ok(new MessageResponse("Lega modificata con successo!"));
    }
    
    @RequestMapping(value="/userLeagues", method=RequestMethod.GET)
    public List<LegheQuery> readLeagueUtente(@RequestParam("iduser") Integer iduser)
    {
    	List<LegheQuery> legheQ = legheService.getLeghe(iduser);
    	return legheQ;
    }
    
    @RequestMapping(value="/publicLeagues", method=RequestMethod.GET)
    public List<Leghe> readPublicLeagueUtente(@RequestParam("iduser") Integer iduser)
    {   
    	List<LegheQuery> legheQ = legheService.getLeghePublic(iduser);
    	List<Leghe> legheFilter = new ArrayList<Leghe>(); 
    	for (LegheQuery l : legheQ){
    		legheFilter.add(LegheConverter.fromBeanLeghe(l));
		}
    	List<Leghe> uniqueByName = Utility.uniqueBy(legheFilter, Leghe::getId);
    	return uniqueByName;
    }

    // LegheController.java
@GetMapping("/pubbliche")
public ResponseEntity<LeagueListResponse> getLeghePubbliche() {
    LeagueListResponse response = legheService.getLeghePubblicheSeparate();
    return ResponseEntity.ok(response);
}
    
}
