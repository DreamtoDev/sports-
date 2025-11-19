package fanta.calcio.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "crossopzionilega")
public class CrossOpzioniLega {
	
	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	 @Column(name="id")
	 private Long id;
	 
	 @Column(name = "idlega")
	 private Integer idlega;
	 
	 @Column(name = "idopzione")
	 private Integer idopzione;
	 
	 @Column(name = "valore")
	 private String valore;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Integer getIdlega() {
		return idlega;
	}

	public void setIdlega(Integer idlega) {
		this.idlega = idlega;
	}

	public Integer getIdopzione() {
		return idopzione;
	}

	public void setIdopzione(Integer idopzione) {
		this.idopzione = idopzione;
	}

	public String getValore() {
		return valore;
	}

	public void setValore(String valore) {
		this.valore = valore;
	}

}
