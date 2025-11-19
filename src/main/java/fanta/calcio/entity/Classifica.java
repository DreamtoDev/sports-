package fanta.calcio.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name = "classifica")
public class Classifica {
	
	  @Id
	  @GeneratedValue(strategy = GenerationType.IDENTITY)
	  @Column(name="idclassifica")
	  private Long idclassifica;
	  
	  @Column(name = "idgiornate")
	  private Integer idgiornate;
	  
	  @Column(name="punteggio")
	  private String punteggio;
	
	  @OneToOne
	  @JoinColumn(name = "idsquadre")
	  private Squadre squadre;
	  
	  @Column(name = "idlega")
	  private Long idlega;
	  
	public Squadre getSquadre() {
		return squadre;
	}

	public void setSquadre(Squadre squadre) {
		this.squadre = squadre;
	}

	public String getPunteggio() {
		return punteggio;
	}

	public void setPunteggio(String punteggio) {
		this.punteggio = punteggio;
	}

	public Long getIdclassifica() {
		return idclassifica;
	}

	public void setIdclassifica(Long idclassifica) {
		this.idclassifica = idclassifica;
	}

	public Integer getIdgiornate() {
		return idgiornate;
	}

	public void setIdgiornate(Integer idgiornate) {
		this.idgiornate = idgiornate;
	}

	public Long getIdlega() {
		return idlega;
	}

	public void setIdlega(Long idlega) {
		this.idlega = idlega;
	}


	
}
