package fanta.calcio.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.hibernate.annotations.Immutable;
import org.hibernate.annotations.Subselect;

@Entity
@Immutable
@Subselect(value="(SELECT SUM(punteggio) AS punteggio, idsquadre, idlega FROM classifica c  GROUP BY idsquadre , idlega ORDER BY punteggio DESC)")
public class ClassificaQuery {
	
	private static final long serialVersionUID = 1L;
	
	 @Id
	 @Column(name="idsquadre")
	 private Long idsquadre;
	 
	 @Column(name="punteggio")
	 private Long punteggio; 
	 
	 @Column(name="idlega")
	 private Long idlega;
	 
	public Long getIdsquadre() {
		return idsquadre;
	}

	public void setIdsquadre(Long idsquadre) {
		this.idsquadre = idsquadre;
	}

	public Long getPunteggio() {
		return punteggio;
	}

	public void setPunteggio(Long punteggio) {
		this.punteggio = punteggio;
	}

	public Long getIdlega() {
		return idlega;
	}

	public void setIdlega(Long idlega) {
		this.idlega = idlega;
	}

}
