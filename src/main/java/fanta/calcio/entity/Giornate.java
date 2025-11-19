package fanta.calcio.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "giornate")
public class Giornate {
	
	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	 @Column(name="idgiornate")
	 private Long idgiornate;
	 
	 @Column(name="descrizione")
	 private String descrizione;
	 
	 @Column(name="tipo")
	 private String tipo;
	 
	 @Column(name="data")
	 private Date data;
	 
	 @Column(name="roundnumber")
	 private Integer roundnumber;
	 
	 @Column(name="squadra1")
	 private String squadra1;
	 
	 @Column(name="squadra2")
	 private String squadra2;
	 
	 @Column(name="punteggio")
	 private String punteggio;
	 
	 @Column(name="stato")
	 private String stato;

	 @Column(name="match_id")
	 private String match_id;
	 
	 @Column(name="orario")
	 private String orario;

	public Long getIdgiornate() {
		return idgiornate;
	}

	public void setIdgiornate(Long idgiornate) {
		this.idgiornate = idgiornate;
	}

	public String getDescrizione() {
		return descrizione;
	}

	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	
	public void setData(Date data) {
		this.data = data;
	}
	
	public Date getData() {
		return this.data;
	}
	
	public void setRoundnumber(Integer roundnumber) {
		this.roundnumber = roundnumber;
	}
	
	public Integer getRoundnumber() {
		return this.roundnumber;
	}

	public String getSquadra1() {
		return squadra1;
	}

	public void setSquadra1(String squadra1) {
		this.squadra1 = squadra1;
	}

	public String getSquadra2() {
		return squadra2;
	}

	public void setSquadra2(String squadra2) {
		this.squadra2 = squadra2;
	}

	public String getPunteggio() {
		return punteggio;
	}

	public void setPunteggio(String punteggio) {
		this.punteggio = punteggio;
	}

	public String getStato() {
		return stato;
	}

	public void setStato(String stato) {
		this.stato = stato;
	}

	public String getMatch_id() {
		return match_id;
	}

	public void setMatch_id(String match_id) {
		this.match_id = match_id;
	}

	public String getOrario() {
		return orario;
	}

	public void setOrario(String orario) {
		this.orario = orario;
	}

}
