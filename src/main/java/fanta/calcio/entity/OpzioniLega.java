package fanta.calcio.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "opzionilega")
public class OpzioniLega{

	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	 @Column(name="id")
	 private Long id;
	 
	 @Column(name = "descrizione")
	 private String descrizione;
	 
	 @Column(name = "valori")
	 private String valori;
	 
	 @Column(name = "default")
	 private String defaultValue;
	 
	 @Column(name = "tipovoto")
	 private String tipovoto;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getDescrizione() {
		return descrizione;
	}

	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}

	public String getValori() {
		return valori;
	}

	public void setValori(String valori) {
		this.valori = valori;
	}

	public String getDefaultValue() {
		return defaultValue;
	}

	public void setDefaultValue(String defaultValue) {
		this.defaultValue = defaultValue;
	}

	public String getTipovoto() {
		return tipovoto;
	}

	public void setTipovoto(String tipovoto) {
		this.tipovoto = tipovoto;
	}
	 
	 
}
