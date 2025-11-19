package fanta.calcio.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;

@Entity
@Table(name = "voti")
@IdClass(VotiId.class)
public class Voti {
	
	 @Id
	 @Column(name="roundnumber")
	 private Long roundnumber;
	 
	 @Id
	 @Column(name="idcalciatore")
	 private Long idcalciatore;
	 
	 @Column(name="voto")
	 private Float voto;

	public Long getRoundnumber() {
		return roundnumber;
	}

	public void setRoundnumber(Long roundnumber) {
		this.roundnumber = roundnumber;
	}

	public Long getIdcalciatore() {
		return idcalciatore;
	}

	public void setIdcalciatore(Long idcalciatore) {
		this.idcalciatore = idcalciatore;
	}

	public Float getVoto() {
		return voto;
	}

	public void setVoto(Float voto) {
		this.voto = voto;
	}
}
