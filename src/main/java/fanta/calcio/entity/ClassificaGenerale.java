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
@Table(name = "classificagenerale")
public class ClassificaGenerale {
	
	  @Id
	  @GeneratedValue(strategy = GenerationType.IDENTITY)
	  @Column(name="idclassificagenerale")
	  private Integer idclassificagenerale;
	
	  @OneToOne
	  @JoinColumn(name = "idsquadre")
	  private Squadre squadre;
	  
	  @Column(name="punteggio")
	  private float punteggio;

	public Integer getIdclassificagenerale() {
		return idclassificagenerale;
	}

	public void setIdclassificagenerale(Integer idclassificagenerale) {
		this.idclassificagenerale = idclassificagenerale;
	}

	public Squadre getSquadre() {
		return squadre;
	}

	public void setSquadre(Squadre squadre) {
		this.squadre = squadre;
	}

	public float getPunteggio() {
		return punteggio;
	}

	public void setPunteggio(float punteggio) {
		this.punteggio = punteggio;
	}

	  

}
