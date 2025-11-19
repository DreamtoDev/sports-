package fanta.calcio.converter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import fanta.calcio.entity.Classifica;
import fanta.calcio.entity.Squadre;
import fanta.calcio.model.ClassificaResponse;

import fanta.calcio.utility.ClassificaComparator;

public class ClassificheConverter {
	
	public static List<ClassificaResponse> fromBeanClassifica(List<Classifica> list, Integer idgiornata, List<Squadre> squadre) {
		List<ClassificaResponse> entity = new ArrayList<ClassificaResponse>();
		if( list.size()>0) {	
			
			for(Squadre sq : squadre) {
			List<Classifica> cla = list.stream()
                    .filter(c -> c.getSquadre().getNomeSquadra().equals(sq.getNomeSquadra()))
                    .collect(Collectors.toList());
			int punteggio = 0;
			int punteggioGiornata = 0;
			for(Classifica cl : cla) {
				punteggio = punteggio + Integer.parseInt(cl.getPunteggio().replace(".0", ""));
				if(cl.getIdgiornate() == idgiornata) {
					punteggioGiornata = Integer.parseInt(cl.getPunteggio().replace(".0", ""));
				}
			}
			ClassificaResponse clres = new ClassificaResponse();
			clres.setPunti(punteggio);
			clres.setPuntiGiornata(punteggioGiornata);
			clres.setTeam(sq.getNomeSquadra());
			clres.setUser(sq.getIduser().getUsername());
			entity.add(clres);
		    }
		}
		Collections.sort(entity, new ClassificaComparator());
		return entity;
	}

}
