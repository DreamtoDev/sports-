package fanta.calcio.controller;


import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import fanta.calcio.model.ControlloFormazioniResponse;
import fanta.calcio.model.SemaforoFormazioni;
import fanta.calcio.model.api.ImportGiocatori;
import fanta.calcio.model.api.ImportPartite;
import fanta.calcio.model.api.ImportStat;
import fanta.calcio.model.api.Player;
import fanta.calcio.model.api.PlayerStatistic;
import fanta.calcio.repository.FormazioniRepository;
import fanta.calcio.service.CalciatoreService;
import fanta.calcio.service.FormazioniService;
import fanta.calcio.service.GiornateService;
import fanta.calcio.service.LegheService;
import fanta.calcio.service.StatisticheService;
import fanta.calcio.service.VotiService;
import fanta.calcio.entity.Calciatore;
import fanta.calcio.entity.Formazioni;
import fanta.calcio.entity.Statistiche;
import fanta.calcio.entity.Giornate;
import fanta.calcio.entity.Leghe;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/apifootball")
public class ApiFootballController {
	
	@Value("${apikey}")
	String apikey;
	
    @Autowired
    CalciatoreService calService;
    
    @Autowired
    GiornateService giorService;
    
    @Autowired
    StatisticheService statService;
    
    @Autowired
    VotiService votiService;
    
    @Autowired
    FormazioniService formazioniService;
    
	@Autowired
	FormazioniRepository forRepository;
	
	@Autowired
	LegheService legheService;
	
	private static final String API_URL = "https://apiv3.apifootball.com/";
	
	
	@GetMapping(value="/giocatori/list")
	public String getGiocatori() {
		try {
			String urlApi = API_URL + "?action=get_teams&league_id=152&APIkey=" + this.apikey;
			System.out.println(urlApi);
			RestTemplate restTemplate = new RestTemplate();
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);
			HttpEntity requestHeader = new HttpEntity(headers);
			ImportGiocatori[] imp;
			imp = restTemplate.getForObject(urlApi, ImportGiocatori[].class);
            String ritorno = String.valueOf(imp.length);
            for (int i = 0; i < imp.length; i++) {
            	List<Player> giocatoriSquadra = imp[i].getPlayers();
            	for (int j = 0; j < giocatoriSquadra.size(); j++) {
            		Calciatore cal = new Calciatore();
            		cal.setAnno("2025");
            		cal.setFoto(giocatoriSquadra.get(j).getPlayer_image());
            		cal.setIdapi(giocatoriSquadra.get(j).getPlayer_id());
            		cal.setNome(giocatoriSquadra.get(j).getPlayer_name());
            		cal.setNumeroMaglia(giocatoriSquadra.get(j).getPlayer_number());
            		cal.setRuolo(giocatoriSquadra.get(j).getPlayer_type());
            		cal.setSquadra(imp[i].getTeam_name());
            		cal.setValore(1000);
            		cal.setCampionato("Premier League");
            		calService.saveCalciatore(cal);
            	}
            }
			return ritorno;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}
	}
	
	@GetMapping(value="/giornate")
	public String getGiornate() {
		try {
			String urlApi = "https://apiv3.apifootball.com/?action=get_events&from=2025-08-25&to=2026-08-26&league_id=302&APIkey=47e7c59d55c80bb3a128c08aef200e949e89af6c986a66ac19cd9481fa313f22";
			RestTemplate restTemplate = new RestTemplate();
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);
			HttpEntity requestHeader = new HttpEntity(headers);
			ImportPartite[] imp;
			imp = restTemplate.getForObject(urlApi, ImportPartite[].class);
            String ritorno = String.valueOf(imp.length);
            for (int i = 0; i < imp.length; i++) {
            	System.out.println(imp[i].getMatch_id());
            	Giornate gior = new Giornate();
                gior.setTipo("La Liga");
                gior.setData(imp[i].getMatch_date());
                gior.setRoundnumber(Integer.parseInt(imp[i].getMatch_round()));
                gior.setSquadra1(imp[i].getMatch_hometeam_name());
                gior.setSquadra2(imp[i].getMatch_awayteam_name());
                gior.setMatch_id(imp[i].getMatch_id());
                gior.setOrario(imp[i].getMatch_time());
                giorService.saveGiornate(gior);
            }
			return ritorno;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}
	}
	
	@GetMapping(value="/statistiche")
	public String getStatistiche(
			@RequestParam("giornata") Integer rn) {
		List<Giornate> gg = giorService.getGiornateRN(rn);
		for (Giornate element : gg) {
			System.out.println(element.getMatch_id());
		try {
			String urlApi = API_URL + "?action=get_statistics&match_id=" + element.getMatch_id() + "&APIkey=" + this.apikey;
			RestTemplate restTemplate = new RestTemplate();
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);
			HttpEntity requestHeader = new HttpEntity(headers);
            String imp;
			imp = restTemplate.getForObject(urlApi, String.class);
			imp = imp.replace(element.getMatch_id(), "test");
			ImportStat statistics;
            ObjectMapper mapper = new ObjectMapper();
            JsonNode node = mapper.readTree(imp);
            statistics = mapper.treeToValue(node, ImportStat.class);
            List<PlayerStatistic> dati = statistics.getTest().getPlayer_statistics();
            for (int j = 0; j < dati.size(); j++) {
            	Statistiche stat = new Statistiche();
            	stat.setMatch_id(element.getMatch_id());
            	stat.setPlayer_acc_crosses(dati.get(j).getPlayer_acc_crosses());
            	stat.setPlayer_key(dati.get(j).getPlayer_key());
            	stat.setPlayer_is_captain(stat.getPlayer_is_captain());
            	stat.setPlayer_shots_total(dati.get(j).getPlayer_shots_total());
            	stat.setPlayer_shots_on_goal(dati.get(j).getPlayer_shots_on_goal());
            	stat.setPlayer_goals(dati.get(j).getPlayer_goals());
            	stat.setPlayer_goals_conceded(dati.get(j).getPlayer_goals_conceded());
            	stat.setPlayer_minus_goals(dati.get(j).getPlayer_minus_goals());
            	stat.setPlayer_assists(dati.get(j).getPlayer_assists());
            	stat.setPlayer_offsides(dati.get(j).getPlayer_offsides());
            	stat.setPlayer_fouls_drawn(dati.get(j).getPlayer_fouls_drawn());
            	stat.setPlayer_fouls_commited(dati.get(j).getPlayer_fouls_commited());
            	stat.setPlayer_tackles(dati.get(j).getPlayer_tackles());
            	stat.setPlayer_blocks(dati.get(j).getPlayer_blocks());
            	stat.setPlayer_total_crosses(dati.get(j).getPlayer_total_crosses());
            	stat.setPlayer_interceptions(dati.get(j).getPlayer_interceptions());
            	stat.setPlayer_clearances(dati.get(j).getPlayer_clearances());
            	stat.setPlayer_dispossesed(dati.get(j).getPlayer_dispossesed());
            	stat.setPlayer_saves(dati.get(j).getPlayer_saves());
            	stat.setPlayer_punches(dati.get(j).getPlayer_punches());
            	stat.setPlayer_saves_inside_box(dati.get(j).getPlayer_saves_inside_box());
            	stat.setPlayer_duels_total(dati.get(j).getPlayer_duels_total());
            	stat.setPlayer_duels_won(dati.get(j).getPlayer_duels_won());
            	stat.setPlayer_aerials_won(dati.get(j).getPlayer_aerials_won());
            	stat.setPlayer_dribble_attempts(dati.get(j).getPlayer_dribble_attempts());
            	stat.setPlayer_dribble_succ(dati.get(j).getPlayer_dribble_succ());
            	stat.setPlayer_dribbled_past(dati.get(j).getPlayer_dribbled_past());
            	stat.setPlayer_yellowcards(dati.get(j).getPlayer_yellowcards());
            	stat.setPlayer_redcards(dati.get(j).getPlayer_redcards());
            	stat.setPlayer_pen_score(dati.get(j).getPlayer_pen_score());
            	stat.setPlayer_pen_miss(dati.get(j).getPlayer_pen_miss());
            	stat.setPlayer_pen_save(dati.get(j).getPlayer_pen_save());
            	stat.setPlayer_pen_committed(dati.get(j).getPlayer_pen_committed());
            	stat.setPlayer_pen_won(dati.get(j).getPlayer_pen_won());
            	stat.setPlayer_hit_woodwork(dati.get(j).getPlayer_hit_woodwork());
            	stat.setPlayer_passes(dati.get(j).getPlayer_passes());
            	stat.setPlayer_passes_acc(dati.get(j).getPlayer_passes_acc());
            	stat.setPlayer_key_passes(dati.get(j).getPlayer_key_passes());
            	stat.setPlayer_minutes_played(dati.get(j).getPlayer_minutes_played());
            	stat.setPlayer_rating(dati.get(j).getPlayer_rating());
            	stat.setPlayer_fouls_drawn(dati.get(j).getPlayer_fouls_drawn());
            	statService.saveStat(stat);
            }
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
		}
		return null;
	}
	
	@GetMapping(value="/generavoti")
	public String generaVori(
			@RequestParam("giornata") Integer rn) {
		try {
			//per ogni formazione generiamo i voti
			//aggiorniamo tutte le classifiche
			List<Formazioni> formazioni = forRepository.findByIdgiornate(Long.valueOf(rn));
			for(int i=0;i<formazioni.size(); i++) {
				votiService.generaVoti(formazioni.get(i).getIdformazioni(), rn);
			} 
  
			return "Voti generati";
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return e.toString();
		}
	}
	
	@GetMapping(value="/aggiornaclassifiche")
	public String aggiornaClassifiche() {
		try {
			long giornata = 16;
			votiService.aggiornaClassifiche(giornata);
			return "classifiche aggiornate";
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return e.toString();
		}
	}
	
	
	@GetMapping(value="/test")
	public String test() {  
		int giornata = 9;
		statService.scaricaStat(giornata);
		List<Formazioni> formazioni = forRepository.findByIdgiornate(Long.valueOf(giornata));
		for(int j=0;j<formazioni.size(); j++) {
			votiService.generaVoti(formazioni.get(j).getIdformazioni(), giornata);
		} 
		votiService.aggiornaClassifiche(Long.valueOf(giornata));
    return null;
	}
	
	/*
	@GetMapping(value="/semaforocambi")
	public SemaforoFormazioni semaforoCambi(@RequestParam("idformazione") Long idformazione) {       
    return formazioniService.semaforoCambi(idformazione);
	}*/
	
	@GetMapping(value="/live")
	public SemaforoFormazioni live(@RequestParam("idformazione") String idformazione) {       
		if(idformazione.equals("carnazza")){ 
			Leghe lega = legheService.getLegaById(1l);
			lega.setLive(true);
			legheService.saveLega(lega);
			int giornata = lega.getGiornataCorrente() + 1;
            for(int i = 0; i < 280; i++) { 
            	System.out.println("Giro nel live +" + i);    
            	try {
            		Thread.sleep(900000);
            		//Thread.sleep(900);
            		statService.scaricaStat(giornata);
        			List<Formazioni> formazioni = forRepository.findByIdgiornate(Long.valueOf(giornata));
        			for(int j=0;j<formazioni.size(); j++) {
        				votiService.generaVoti(formazioni.get(j).getIdformazioni(), giornata);
        			} 
        			votiService.aggiornaClassifiche(Long.valueOf(giornata));
            	}catch(InterruptedException e) {
            		Thread.currentThread().interrupt();
            		System.err.println("Thread interrotto per :" + e.getMessage());
            	}
            }
            lega.setGiornataCorrente(giornata);
			lega.setLive(false);
			legheService.saveLega(lega);
		}
    return null;
	}
	


}