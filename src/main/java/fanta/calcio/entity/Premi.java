package fanta.calcio.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "premi")
public class Premi {
	
	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	 @Column(name="idpremio")
	 private Long idpremio;
	 
	 @Column(name="posizione")
	 private String posizione;
	 
	 @Column(name="premio")
	 private String premio;
	 
	 @Column(name="descrizione")
	 private String descrizione;
	 
	 @Column(name="idlega")
	 private Long idlega;

	public Long getIdpremio() {
		return idpremio;
	}

	public void setIdpremio(Long idpremio) {
		this.idpremio = idpremio;
	}

	public String getPosizione() {
		return posizione;
	}

	public void setPosizione(String posizione) {
		this.posizione = posizione;
	}

	public String getPremio() {
		return premio;
	}

	public void setPremio(String premio) {
		this.premio = premio;
	}

	public String getDescrizione() {
		return descrizione;
	}

	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}

	public Long getIdlega() {
		return idlega;
	}

	public void setIdlega(Long idlega) {
		this.idlega = idlega;
	}
	 

}
