package fanta.calcio.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import fanta.calcio.entity.Calciatore;
import fanta.calcio.entity.Statistiche;
import fanta.calcio.model.CalciatoriImport;
import fanta.calcio.model.MessageResponse;
import fanta.calcio.model.NewTeamRequest;
import fanta.calcio.model.StatisticheModel;
import fanta.calcio.service.CalciatoreService;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api")
public class CalciatoreController {
	
    @Autowired
    CalciatoreService cService;
    
    @RequestMapping(value="/lista/calciatori", method=RequestMethod.GET)
    public List<Calciatore> readCalciatori() {
        return cService.getCalciatori();
    }
    
    @RequestMapping(value="/lista/calciatori/filtri", method=RequestMethod.GET)
    public List<Calciatore> readCalciatoriFiltri(
    		@RequestParam(value = "ruolo", required = false, defaultValue = "") String ruolo,
    		@RequestParam("anno") String anno,
    		@RequestParam(value = "nome", required = false, defaultValue = "") String nome,
    		@RequestParam(value = "squadra", required = false, defaultValue = "") String squadra,
    		@RequestParam(value = "valore", required = false, defaultValue = "") String valore) {
        return cService.getCalciatori(ruolo, squadra, anno, nome, valore);
    }
    
    @RequestMapping(value="/calciatore/statistiche", method=RequestMethod.GET)
    public StatisticheModel readCalciatoreStatistiche(
    		@RequestParam(value = "idApi", required = false, defaultValue = "") String playerKey) {
        return cService.getStatische(playerKey);
    }
    
    @RequestMapping(value="/calciatore/mediastatistiche", method=RequestMethod.GET)
    public StatisticheModel readCalciatoreMediaStatistiche(
    		@RequestParam(value = "idApi", required = false, defaultValue = "") String playerKey) {
        return cService.getStatischeMedia(playerKey);
    }
    
    @RequestMapping(value="/calciatore/statistichegiornata", method=RequestMethod.GET)
    public Statistiche readCalciatoreGiornataStatistiche(
    		@RequestParam(value = "idApi", required = false, defaultValue = "") String playerKey,
    		@RequestParam(value = "giornata", required = false, defaultValue = "") Integer giornata) {
        return cService.getStatischeGiornata(playerKey, giornata);
    }
    
    @RequestMapping(value="/calciatore/valori", method=RequestMethod.GET)
    public int[]  readCalciatoreValori(
    		@RequestParam(value = "idCalciatore", required = false, defaultValue = "") String idCalciatore) {
    	 int[] sample = { 1, 2, 3, 4 };
    	 return sample;
    }
    
    @RequestMapping(value="/lista/inserisci", method=RequestMethod.POST)
    public ResponseEntity<?> insertCalciatori(@RequestBody CalciatoriImport calciatori) {
    	cService.insertCalciatori(calciatori);
    	return ResponseEntity.ok(new MessageResponse("Calciatori inseriti con successo!"));
    }
    
    @GetMapping(value="/lista/calciatore")
    public Calciatore getCalciatore(@RequestParam("idcalciatore") Long id) {
    	return cService.loadCalciatoreById(id);
    }

}
