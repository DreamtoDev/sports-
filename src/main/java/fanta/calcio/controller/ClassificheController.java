package fanta.calcio.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import fanta.calcio.entity.Calciatore;
import fanta.calcio.entity.Classifica;
import fanta.calcio.entity.ClassificaGenerale;
import fanta.calcio.entity.ClassificaQuery;
import fanta.calcio.entity.Formazioni;
import fanta.calcio.entity.Premi;
import fanta.calcio.entity.Voti;
import fanta.calcio.model.ClassificaResponse;
import fanta.calcio.service.CalciatoreService;
import fanta.calcio.service.ClassificaService;
import fanta.calcio.service.FormazioniService;
import fanta.calcio.service.PremiService;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/classifiche")
public class ClassificheController {

    @Autowired
    ClassificaService claService;
    
    @Autowired
    CalciatoreService calcService;
    
    @Autowired
    FormazioniService forService;
    
    @Autowired
    PremiService premiService;
    
    @RequestMapping(value="/premi", method=RequestMethod.GET)
    public List<Premi> getPremi(@RequestParam("idlega") Long id) {
        return premiService.getPremi(id);
    }
    
    @RequestMapping(value="/generale", method=RequestMethod.GET)
    public List<ClassificaGenerale> getCLassificaGenerale() {
        return claService.getClassificaGenerale();
    }
    
    @RequestMapping(value="/lega", method=RequestMethod.GET)
    public List<ClassificaQuery> getCLassificaPerLega(@RequestParam("idlega") Long id) {
        return claService.getClassificaPerLeghe(id);
    }
    
    @RequestMapping(value="/giornata", method=RequestMethod.GET)
    public List<Classifica> getCLassificaGiornata(@RequestParam("idGiornata") Long id) {
        return claService.getClassificaParziale(id);
    }
    
    @RequestMapping(value="/giornatalega", method=RequestMethod.GET)
    public List<ClassificaResponse> getCLassificaGiornataLega(@RequestParam("idGiornata") Integer id, @RequestParam("idlega") Long idlega) {  	
        return claService.getClassificaPerLegheGiornate(id, idlega);
    }
    
    @GetMapping(value="/punteggiGiornata", params={"idGiornata"})
    public List<Voti> getPunteggiGiornata(@RequestParam("idGiornata") Long id) {
        return claService.getVotiGiornata(id);
    }
    
    @GetMapping(value="/punteggiGiornataUtente", params={"idGiornata", "idsquadre"})
    public Map<String, Object> getPunteggiGiornataUtente(@RequestParam("idGiornata") Long idgiornata, @RequestParam("idsquadre") Long idsquadre) {
    	Formazioni lineup = forService.loadFormazioneByIdsquadre(idsquadre, idgiornata);
    	
    	ArrayList<Long> idcalciatori = new ArrayList<>();
    	idcalciatori.add(lineup.getCalciatore1().getIdcalciatore());
    	idcalciatori.add(lineup.getCalciatore2().getIdcalciatore());
    	idcalciatori.add(lineup.getCalciatore3().getIdcalciatore());
    	idcalciatori.add(lineup.getCalciatore4().getIdcalciatore());
    	idcalciatori.add(lineup.getCalciatore5().getIdcalciatore());
    	idcalciatori.add(lineup.getCalciatore6().getIdcalciatore());
    	idcalciatori.add(lineup.getCalciatore7().getIdcalciatore());
    	idcalciatori.add(lineup.getCalciatore8().getIdcalciatore());
    	idcalciatori.add(lineup.getCalciatore9().getIdcalciatore());
    	idcalciatori.add(lineup.getCalciatore10().getIdcalciatore());
    	idcalciatori.add(lineup.getCalciatore11().getIdcalciatore());
    	idcalciatori.add(lineup.getIdpanchina1().getIdcalciatore());
    	idcalciatori.add(lineup.getIdpanchina2().getIdcalciatore());
    	idcalciatori.add(lineup.getIdpanchina3().getIdcalciatore());
    	idcalciatori.add(lineup.getIdpanchina4().getIdcalciatore());
    	idcalciatori.add(lineup.getIdpanchina5().getIdcalciatore());
    	idcalciatori.add(lineup.getIdpanchina6().getIdcalciatore());
    	idcalciatori.add(lineup.getIdpanchina7().getIdcalciatore());
    	idcalciatori.add(lineup.getIdpanchina8().getIdcalciatore());
    	idcalciatori.add(lineup.getIdcapitano().getIdcalciatore());
    	
    	List<Voti> voti = claService.getVotiGiornataIn(idgiornata,idcalciatori);
    	
    	HashMap<String, Object> container = new HashMap<>();
    	container.put("lineup", lineup);
    	container.put("voti",voti);
    	
        return container;
    }
    
    @GetMapping(value="/punteggiCalciatore")
    public Map<String, Object> getPunteggiCalciatore(@RequestParam("idcalciatore") Long id) {
    	List<Voti> voti = claService.getVotiCalciatore(id);
    	Calciatore dati = calcService.loadCalciatoreById(id);
    	
    	HashMap<String, Object> container = new HashMap<>();
    	container.put("dati", dati);	
    	container.put("voti",voti);
    	
        return container;
    }
}
