package fanta.calcio.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import fanta.calcio.entity.TecConfig;
import fanta.calcio.model.Configuration;
import fanta.calcio.model.ImageList;
import fanta.calcio.repository.TecConfigRepository;


@Service
public class TecConfigService {
	
	@Autowired
    TecConfigRepository tecRepository; 
	
	public List<TecConfig> getTecAll() {
	    return tecRepository.findAll();
	}
	
	@Transactional
	public TecConfig loadTecByKey(String key) throws UsernameNotFoundException {
		TecConfig tec = tecRepository.findByKey(key)
				.orElseThrow(() -> new UsernameNotFoundException("Config Not Found with key: " + key));
		return tec;
	}
	
	public Configuration conf() {
		Configuration conf = new Configuration();
		conf.setLogoAlt("");
		conf.setLogoPath("assets/images/logo.png");
		conf.setLogoType(1);
		conf.setMetaDescription("Fantafutball");
		conf.setSubtitle("Il fantacalcio per tutti");
		conf.setTitle("Serie A");
		return conf;	
	}
	
	public ImageList image() {
		//la lista va spostata a DB
		ImageList im = new ImageList();
		ArrayList list_name = new ArrayList();
		list_name.add("atalanta.png");
		list_name.add("bologna.png");
		list_name.add("cagliari.png");
		list_name.add("empoli.png");
		list_name.add("fiorentina.png");
		list_name.add("genoa.png");
		list_name.add("inter.png");
		list_name.add("juventus.png");
		list_name.add("lazio.png");
		list_name.add("milan.png");
		list_name.add("napoli.png");
		list_name.add("roma.png");
		list_name.add("salernitana.png");
		list_name.add("sampdoria.png");
		list_name.add("sassuolo.png");
		list_name.add("spezia.png");
		list_name.add("torino.png");
		list_name.add("udinese.png");
		list_name.add("venezia.png");
		list_name.add("verona.png");
        im.setImages(list_name);
		return im;	
	}

}
