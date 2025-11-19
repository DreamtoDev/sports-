package fanta.calcio.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import fanta.calcio.entity.Squadre;
import fanta.calcio.entity.User;
import fanta.calcio.model.MessageResponse;
import fanta.calcio.model.NewTeamRequest;
import fanta.calcio.service.CalciatoreService;
import fanta.calcio.service.LegheService;
import fanta.calcio.service.SquadreService;
import fanta.calcio.service.UserService;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/squadre")
public class SquadreController {
	
    @Autowired
    SquadreService sqService;
    
    @Autowired
    CalciatoreService calService;
    
    @Autowired 
    LegheService legaService;
    
    @Autowired 
    UserService userService;
    
    @RequestMapping(value="/crea", method=RequestMethod.POST)
    public ResponseEntity<?> readSquadre(
    		@RequestBody NewTeamRequest team,
    		@RequestParam("iduser") Long iduser,
    		@RequestParam("idlega") Long idlega) {
    	//solo una squadra
    	Optional<User> utente = userService.getById(iduser);
    	Squadre sq = new Squadre();
    	sq.setIduser(utente.get());
    	sq.setIdlega(legaService.getLegaById(idlega));
    	sq.setNomeSquadra(team.getNomeSquadra());
    	sq.setCalciatore1(calService.loadCalciatoreById(team.getIdcalciatore1()));
    	sq.setCalciatore2(calService.loadCalciatoreById(team.getIdcalciatore2()));
    	sq.setCalciatore3(calService.loadCalciatoreById(team.getIdcalciatore3()));
    	sq.setCalciatore4(calService.loadCalciatoreById(team.getIdcalciatore4()));
    	sq.setCalciatore5(calService.loadCalciatoreById(team.getIdcalciatore5()));
    	sq.setCalciatore6(calService.loadCalciatoreById(team.getIdcalciatore6()));
    	sq.setCalciatore7(calService.loadCalciatoreById(team.getIdcalciatore7()));
    	sq.setCalciatore8(calService.loadCalciatoreById(team.getIdcalciatore8()));
    	sq.setCalciatore9(calService.loadCalciatoreById(team.getIdcalciatore9()));
    	sq.setCalciatore10(calService.loadCalciatoreById(team.getIdcalciatore10()));
    	sq.setCalciatore11(calService.loadCalciatoreById(team.getIdcalciatore11()));
    	sq.setCalciatore12(calService.loadCalciatoreById(team.getIdcalciatore12()));
    	sq.setCalciatore13(calService.loadCalciatoreById(team.getIdcalciatore13()));
    	sq.setCalciatore14(calService.loadCalciatoreById(team.getIdcalciatore14()));
    	sq.setCalciatore15(calService.loadCalciatoreById(team.getIdcalciatore15()));
    	sq.setCalciatore16(calService.loadCalciatoreById(team.getIdcalciatore16()));
    	sq.setCalciatore17(calService.loadCalciatoreById(team.getIdcalciatore17()));
    	sq.setCalciatore18(calService.loadCalciatoreById(team.getIdcalciatore18()));
    	sq.setCalciatore19(calService.loadCalciatoreById(team.getIdcalciatore19()));
    	sq.setCalciatore20(calService.loadCalciatoreById(team.getIdcalciatore20()));
    	sq.setCalciatore21(calService.loadCalciatoreById(team.getIdcalciatore21()));
    	sq.setCalciatore22(calService.loadCalciatoreById(team.getIdcalciatore22()));
    	sq.setCalciatore23(calService.loadCalciatoreById(team.getIdcalciatore23()));
    	sq.setCalciatore24(calService.loadCalciatoreById(team.getIdcalciatore24()));
    	sq.setCalciatore25(calService.loadCalciatoreById(team.getIdcalciatore25()));
    	sq.setCrediti(team.getCrediti());
    	sqService.createTeam(sq);
    	return ResponseEntity.ok(new MessageResponse("Squadra creata con successo!"));
    }
    
    @RequestMapping(value="/modifica", method=RequestMethod.POST)
    public ResponseEntity<?> modificaquadre(@RequestBody NewTeamRequest team,
    		@RequestParam("iduser") Long iduser,
    		@RequestParam("idlega") Long idlega
    	) {
    	//solo una squadra
    	Squadre sq = sqService.loadSquadraByIduserAndIdLega(iduser,legaService.getLegaById(idlega));
    	//sq.setIduser(team.getIduser());
    	sq.setNomeSquadra(team.getNomeSquadra());
    	sq.setCalciatore1(calService.loadCalciatoreById(team.getIdcalciatore1()));
    	sq.setCalciatore2(calService.loadCalciatoreById(team.getIdcalciatore2()));
    	sq.setCalciatore3(calService.loadCalciatoreById(team.getIdcalciatore3()));
    	sq.setCalciatore4(calService.loadCalciatoreById(team.getIdcalciatore4()));
    	sq.setCalciatore5(calService.loadCalciatoreById(team.getIdcalciatore5()));
    	sq.setCalciatore6(calService.loadCalciatoreById(team.getIdcalciatore6()));
    	sq.setCalciatore7(calService.loadCalciatoreById(team.getIdcalciatore7()));
    	sq.setCalciatore8(calService.loadCalciatoreById(team.getIdcalciatore8()));
    	sq.setCalciatore9(calService.loadCalciatoreById(team.getIdcalciatore9()));
    	sq.setCalciatore10(calService.loadCalciatoreById(team.getIdcalciatore10()));
    	sq.setCalciatore11(calService.loadCalciatoreById(team.getIdcalciatore11()));
    	sq.setCalciatore12(calService.loadCalciatoreById(team.getIdcalciatore12()));
    	sq.setCalciatore13(calService.loadCalciatoreById(team.getIdcalciatore13()));
    	sq.setCalciatore14(calService.loadCalciatoreById(team.getIdcalciatore14()));
    	sq.setCalciatore15(calService.loadCalciatoreById(team.getIdcalciatore15()));
    	sq.setCalciatore16(calService.loadCalciatoreById(team.getIdcalciatore16()));
    	sq.setCalciatore17(calService.loadCalciatoreById(team.getIdcalciatore17()));
    	sq.setCalciatore18(calService.loadCalciatoreById(team.getIdcalciatore18()));
    	sq.setCalciatore19(calService.loadCalciatoreById(team.getIdcalciatore19()));
    	sq.setCalciatore20(calService.loadCalciatoreById(team.getIdcalciatore20()));
    	sq.setCalciatore21(calService.loadCalciatoreById(team.getIdcalciatore21()));
    	sq.setCalciatore22(calService.loadCalciatoreById(team.getIdcalciatore22()));
    	sq.setCalciatore23(calService.loadCalciatoreById(team.getIdcalciatore23()));
    	sq.setCalciatore24(calService.loadCalciatoreById(team.getIdcalciatore24()));
    	sq.setCalciatore25(calService.loadCalciatoreById(team.getIdcalciatore25()));
    	sq.setCrediti(team.getCrediti());
    	sqService.createTeam(sq);
    	return ResponseEntity.ok(new MessageResponse("Squadra creata con successo!"));
    }

    @RequestMapping(value="/utente", method=RequestMethod.GET)
    public ResponseEntity<?> readSquadreUtente(
    		@RequestParam("iduser") Long iduser,
    		@RequestParam("idlega") Long idlega) 
    {
    	return ResponseEntity.ok(sqService.loadSquadraByIduserAndIdLega(iduser,legaService.getLegaById(idlega)));
    }
    
    @RequestMapping(value="/getTeam", method=RequestMethod.GET)
    public ResponseEntity<?> readTeam(
    		@RequestParam("idsquadre") Long idsquadre,
    		@RequestParam("idlega") Long idlega) 
    {
    	return ResponseEntity.ok(sqService.loadSquadraByIdSquadreAndIdLega(idsquadre,legaService.getLegaById(idlega)));
    }
}
