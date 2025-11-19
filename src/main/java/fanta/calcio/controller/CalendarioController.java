package fanta.calcio.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import fanta.calcio.entity.Giornate;
import fanta.calcio.entity.Leghe;
import fanta.calcio.model.Calciomercato;
import fanta.calcio.model.GiornataModel;
import fanta.calcio.model.LiveModel;
import fanta.calcio.service.GiornateService;
import fanta.calcio.service.LegheService;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/calendario")
public class CalendarioController {
	
    @Autowired
    GiornateService giorService;
    
    @Autowired
    LegheService legaService;
    
    @RequestMapping(value="/lista/giornate", method=RequestMethod.GET)
    public List<Giornate> readAllConfig() {
        return giorService.getGiornate();
    }
    
    @RequestMapping(value="/lista/giornatedisponibili", method=RequestMethod.GET)
    public List<Giornate> readAllGiorDis() {
        return giorService.getGiornateDis();
    }
    
    @RequestMapping(value="/singleGiornata", method=RequestMethod.GET)
    public Giornate readSingleConfig(@RequestParam("idGiornata") Long id) {
    	return giorService.loadGiornataById(id);
    }
    
    @RequestMapping(value="/calciomercato", method=RequestMethod.GET)
    public Calciomercato calciomercato() {
    	Calciomercato cal = new Calciomercato();
    	cal.setOpen(false);
    	return cal;
    }
    
    @RequestMapping(value="/live", method=RequestMethod.GET)
    public LiveModel getLive() {
    	Leghe l = new Leghe();
    	l = legaService.getLegaById(1L);
    	LiveModel live = new LiveModel();
    	live.setLive(l.getLive());
    	return live;
    }

}
