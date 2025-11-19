package fanta.calcio.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import fanta.calcio.repository.ClassificaGeneraleRepository;
import fanta.calcio.repository.ClassificaRepository;
import fanta.calcio.repository.FormazioniRepository;
import fanta.calcio.repository.OpzioniLegaPersonalizzateRepository;
import fanta.calcio.repository.OpzioniLegaRepository;
import fanta.calcio.repository.StatisticheRepository;
import fanta.calcio.repository.VotiFormazioniRepository;
import fanta.calcio.entity.Calciatore;
import fanta.calcio.entity.Formazioni;
import fanta.calcio.entity.Giornate;
import fanta.calcio.entity.VotiFormazioni;
import fanta.calcio.entity.Statistiche;
import fanta.calcio.entity.OpzioniLega;
import fanta.calcio.entity.ClassificaGenerale;
import fanta.calcio.entity.Classifica;
import fanta.calcio.entity.OpzioniLegaPersonalizzate;

@Service
public class VotiService {
	
	@Autowired
    FormazioniRepository forRepository;
	
	@Autowired
	StatisticheRepository staRepository;
	
	@Autowired
	OpzioniLegaRepository opzRepository;
	
	@Autowired
	OpzioniLegaPersonalizzateRepository opzpRepository;
	
	@Autowired
	VotiFormazioniRepository votiForRepository;
	
	@Autowired
	ClassificaGeneraleRepository classificaGeneraleRepository;
	
	@Autowired
	ClassificaRepository classificaRepository;
	
    @Autowired
    GiornateService giorService;
	
	
	public VotiFormazioni getVoti(long idformazione) {
	    return votiForRepository.findByFormazione(idformazione);
	}

	public void generaVoti(Long idFormazione, int rn) {
		//per ogni calciatore devo trovare il matchid
		Formazioni formazione = new Formazioni();
		VotiFormazioni voti = new VotiFormazioni();
		VotiFormazioni votiFind = votiForRepository.findByFormazioneAndGiornata(idFormazione, rn);
    	if (votiFind != null) {
    		voti = votiFind;
    	}
		formazione = forRepository.findByIdformazioni(idFormazione);
		OpzioniLegaPersonalizzate opzp = new OpzioniLegaPersonalizzate();
		opzp = opzpRepository.findByIdlega(formazione.getSquadre().getIdlega().getId());
		if(opzp == null) {
			Long principale = (long) 1;
			opzp = opzpRepository.findByIdlega(principale);
		}
		//voti.setIdformazioni(idFormazione);
		voti.setFormazione(idFormazione);
		voti.setCalciatore1(calcolo(formazione.getCalciatore1(),opzp, getMachId(formazione.getCalciatore1(), rn)));
		voti.setCalciatore2(calcolo(formazione.getCalciatore2(),opzp, getMachId(formazione.getCalciatore2(), rn)));
		voti.setCalciatore3(calcolo(formazione.getCalciatore3(),opzp, getMachId(formazione.getCalciatore3(), rn)));
		voti.setCalciatore4(calcolo(formazione.getCalciatore4(),opzp, getMachId(formazione.getCalciatore4(), rn)));
		voti.setCalciatore5(calcolo(formazione.getCalciatore5(),opzp, getMachId(formazione.getCalciatore5(), rn)));
		voti.setCalciatore6(calcolo(formazione.getCalciatore6(),opzp, getMachId(formazione.getCalciatore6(), rn)));
		voti.setCalciatore7(calcolo(formazione.getCalciatore7(),opzp, getMachId(formazione.getCalciatore7(), rn)));
		voti.setCalciatore8(calcolo(formazione.getCalciatore8(),opzp, getMachId(formazione.getCalciatore8(), rn)));
		voti.setCalciatore9(calcolo(formazione.getCalciatore9(),opzp, getMachId(formazione.getCalciatore9(), rn)));
		voti.setCalciatore10(calcolo(formazione.getCalciatore10(),opzp, getMachId(formazione.getCalciatore10(), rn)));
		voti.setCalciatore11(calcolo(formazione.getCalciatore11(),opzp, getMachId(formazione.getCalciatore11(), rn)));
		voti.setGiornata(rn);
		votiForRepository.save(voti);
	}
	
	public String getMachId(Calciatore cal, int rn) {
		String squadtra = cal.getSquadra();
		System.out.println(cal.getNome());
		System.out.println(squadtra);
		Giornate gior = giorService.getMachId1(rn, squadtra);
		if(gior == null) {
			gior = giorService.getMachId2(rn, squadtra);
		}
		return gior.getMatch_id();
	}
	
	public float calcolo(Calciatore player_key, OpzioniLegaPersonalizzate opzp, String matchId) {
		String key = player_key.getIdapi();
		Statistiche stat = new Statistiche();
		stat = staRepository.findByPlayerkeyAndMatchid(key, matchId);
		float voto = 0;
		if (stat == null) {
			//System.out.println("il giocatore non ha statistiche " + key + " " +
					//player_key.getNome());
			System.out.println("matchid " + matchId);
		}else {
		//minutaggio
		if(Integer.parseInt(stat.getPlayer_minutes_played()) > 45) {
			voto = voto + Float.parseFloat(opzp.getTrentacinque());
		}
		if(Integer.parseInt(stat.getPlayer_minutes_played()) >= 90) {
			voto = voto + Float.parseFloat(opzp.getTrentasei());
		}
		//manca sostituzione
		voto = voto + (Float.parseFloat(stat.getPlayer_shots_total()) * Float.parseFloat(opzp.getDue()));
		voto = voto + (Float.parseFloat(stat.getPlayer_shots_on_goal()) * Float.parseFloat(opzp.getTre()));
		voto = voto + (Float.parseFloat(stat.getPlayer_goals())) * Float.parseFloat(opzp.getQuattro());
		voto = voto - (Float.parseFloat(stat.getPlayer_goals_conceded())) * Float.parseFloat(opzp.getCinque());
		voto = voto + (Float.parseFloat(stat.getPlayer_assists())) * Float.parseFloat(opzp.getSei());
		voto = voto - (Float.parseFloat(stat.getPlayer_offsides())) * Float.parseFloat(opzp.getSette());
		//capire perchè non ha inserito i valori
		//voto = voto + (Float.parseFloat(stat.getPlayer_fouls_drawn())) * Float.parseFloat(opz.get(8).getDefaultValue());
		voto = voto - (Float.parseFloat(stat.getPlayer_fouls_commited())) * Float.parseFloat(opzp.getNove());
		voto = voto + (Float.parseFloat(stat.getPlayer_tackles())) * Float.parseFloat(opzp.getDieci());
		voto = voto + (Float.parseFloat(stat.getPlayer_blocks())) * Float.parseFloat(opzp.getUndici());
		voto = voto + (Float.parseFloat(stat.getPlayer_total_crosses())) * Float.parseFloat(opzp.getDodici());
		voto = voto + (Float.parseFloat(stat.getPlayer_acc_crosses())) * Float.parseFloat(opzp.getTredici());
		voto = voto + (Float.parseFloat(stat.getPlayer_interceptions())) * Float.parseFloat(opzp.getQuattordici());
		voto = voto + (Float.parseFloat(stat.getPlayer_clearances())) * Float.parseFloat(opzp.getQuindici());
		voto = voto - (Float.parseFloat(stat.getPlayer_dispossesed())) * Float.parseFloat(opzp.getSedici());
		voto = voto + (Float.parseFloat(stat.getPlayer_saves())) * Float.parseFloat(opzp.getDiciassette());
		voto = voto + (Float.parseFloat(stat.getPlayer_saves_inside_box())) * Float.parseFloat(opzp.getDiciotto());
		voto = voto + (Float.parseFloat(stat.getPlayer_duels_total())) * Float.parseFloat(opzp.getDiciannove());
		voto = voto + (Float.parseFloat(stat.getPlayer_duels_won())) * Float.parseFloat(opzp.getVenti());
		voto = voto + (Float.parseFloat(stat.getPlayer_aerials_won())) * Float.parseFloat(opzp.getVentuno());
		voto = voto + (Float.parseFloat(stat.getPlayer_dribble_attempts())) * Float.parseFloat(opzp.getVentidue());
		voto = voto + (Float.parseFloat(stat.getPlayer_dribble_succ())) * Float.parseFloat(opzp.getVentitre());
		voto = voto - (Float.parseFloat(stat.getPlayer_dribbled_past())) * Float.parseFloat(opzp.getVentiquattro());
		voto = voto - (Float.parseFloat(stat.getPlayer_yellowcards())) * Float.parseFloat(opzp.getVenticinque());
		voto = voto - (Float.parseFloat(stat.getPlayer_redcards())) * Float.parseFloat(opzp.getVentisei());
		voto = voto + (Float.parseFloat(stat.getPlayer_pen_score())) * Float.parseFloat(opzp.getVentisette());
		voto = voto - (Float.parseFloat(stat.getPlayer_pen_miss())) * Float.parseFloat(opzp.getVentotto());
		voto = voto + (Float.parseFloat(stat.getPlayer_pen_save())) * Float.parseFloat(opzp.getVentinove());
		voto = voto - (Float.parseFloat(stat.getPlayer_pen_committed())) * Float.parseFloat(opzp.getTrenta());
		voto = voto + (Float.parseFloat(stat.getPlayer_hit_woodwork())) * Float.parseFloat(opzp.getTrentuno());
		voto = voto + (Float.parseFloat(stat.getPlayer_passes())) * Float.parseFloat(opzp.getTrentadue());
		voto = voto + (Float.parseFloat(stat.getPlayer_passes_acc())) * Float.parseFloat(opzp.getTrentatre());
		voto = voto + (Float.parseFloat(stat.getPlayer_key_passes())) * Float.parseFloat(opzp.getTrentaquattro());
		//System.out.println("Voto " + voto);
		}
        return voto;
	}
	
	public void aggiornaClassifiche(long giornata) {
		List<Formazioni> formazioni = forRepository.findByIdgiornate(giornata);
		for(int i=0;i<formazioni.size(); i++) {
			VotiFormazioni voti = new VotiFormazioni();
			voti = votiForRepository.findByFormazione(formazioni.get(i).getIdformazioni());
			float somma = 0;
			float sommaG = 0;
			float sommaGCLa = 0;
			somma = voti.getCalciatore1() + voti.getCalciatore2() + voti.getCalciatore3() + voti.getCalciatore4()
			 + voti.getCalciatore5() + voti.getCalciatore6() + voti.getCalciatore7() + voti.getCalciatore8()
			 + voti.getCalciatore9() + voti.getCalciatore10() + voti.getCalciatore11();
			System.out.println("Voto " + somma);
			Classifica cla = new Classifica();
			cla = classificaRepository.findByIdgiornateAndSquadre(Math.round(giornata), formazioni.get(i).getSquadre());
			if(cla != null) {
				   sommaGCLa = somma;
				   System.out.println("Somma " + sommaGCLa);
				   cla.setPunteggio(Float.toString(sommaGCLa));
				   classificaRepository.save(cla);
				} else {
					   Classifica claN = new Classifica();
					   sommaGCLa = somma;
					   System.out.println("Somma " + sommaGCLa);
					   claN.setPunteggio(Float.toString(sommaGCLa));
					   claN.setSquadre(formazioni.get(i).getSquadre());
					   claN.setIdgiornate(Math.round(giornata));
					   claN.setIdlega(formazioni.get(i).getSquadre().getIdlega().getId());
					   classificaRepository.save(claN);
				} 
		} 
	}

}
