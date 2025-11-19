package fanta.calcio.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import fanta.calcio.entity.Giornate;
import fanta.calcio.entity.Statistiche;
import fanta.calcio.model.api.ImportStat;
import fanta.calcio.model.api.PlayerStatistic;
import fanta.calcio.repository.StatisticheRepository;

@Service
public class StatisticheService {
	
	@Value("${apikey}")
	String apikey;
	
	@Autowired
    StatisticheRepository statRepository;
	
    @Autowired
    GiornateService giorService;
    
    private static final String API_URL = "https://apiv3.apifootball.com/";
	
	public Statistiche saveStat(Statistiche cal) {
	    return statRepository.save(cal);
	}
	
	public Statistiche findStat(String kye, String match) {
	    return statRepository.findByPlayerkeyAndMatchid(kye, match);
	}
	
	public void scaricaStat(Integer rn) {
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
            	Statistiche statFind = statRepository.findByPlayerkeyAndMatchid(dati.get(j).getPlayer_key(), element.getMatch_id());
            	if (statFind != null) {
            		stat = statFind;
            	}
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
            	statRepository.save(stat);	
            }
		} catch (Exception e) {
			e.printStackTrace();
		}
		}
		
	}

}
