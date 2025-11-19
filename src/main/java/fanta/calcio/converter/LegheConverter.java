package fanta.calcio.converter;

import fanta.calcio.entity.Leghe;
import fanta.calcio.entity.LegheQuery;

public class LegheConverter {
	
	public static Leghe fromBeanLeghe(LegheQuery bean) {
		Leghe entity = new Leghe();
        entity.setDurata(bean.getDurata());
        entity.setId(bean.getId());
        entity.setIdcreatore(bean.getIdcreatore());
        entity.setName(bean.getName());
        entity.setNumgiocatori(bean.getNumgiocatori());
        entity.setPartecipanti(bean.getPartecipanti());
        entity.setStato(bean.getStato());
        entity.setTipo(bean.getTipo());
		return entity;
	}

}
