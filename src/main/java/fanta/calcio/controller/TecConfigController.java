package fanta.calcio.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import fanta.calcio.entity.TecConfig;
import fanta.calcio.model.Configuration;
import fanta.calcio.model.ImageList;
import fanta.calcio.service.TecConfigService;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api")
public class TecConfigController {
	
    @Autowired
    TecConfigService tecService;
    
    @RequestMapping(value="/lista/tec", method=RequestMethod.GET)
    public List<TecConfig> readAllConfig() {
        return tecService.getTecAll();
    }
    
    @RequestMapping(value="/singleTec", method=RequestMethod.GET)
    public TecConfig readSingleConfig(@RequestParam("key") String key) {
    	return tecService.loadTecByKey(key);
    }
    
    @RequestMapping(value="/configuration", method=RequestMethod.GET)
    public Configuration getConf() {
    	return tecService.conf();
    }
    
    @RequestMapping(value="/images", method=RequestMethod.GET)
    public ImageList getImageList() {
    	return tecService.image();
    }

}
