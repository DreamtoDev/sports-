package fanta.calcio.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "calciatore")
public class Calciatore implements Serializable {
	
	private static long serialVersionUID = -2228784815938588107L;
	
	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	 @Column(name="idcalciatore")
	 private Long idcalciatore;
	        
	  @Column(name="nome")
	  private String nome;
	        
	  @Column(name="squadra")
	  private String squadra;
	        
	  @Column(name="ruolo")
	  private String ruolo;
	  
	  @Column(name="valore")
	  private Integer valore;
	  
	  @Column(name="anno")
	  private String anno;
	        
	  @Column(name="foto")
	  private String foto;
	  
	  @Column(name="id_api")
	  private String idapi;
	  
	  @Column(name="numero_maglia")
	  private String numeroMaglia;
	  
	  @Column(name="campionato")
	  private String campionato;
	  
	  @Column(name="availabity")
	  private String availabity;

	public Long getIdcalciatore() {
		return idcalciatore;
	}

	public void setIdcalciatore(Long idcalciatore) {
		this.idcalciatore = idcalciatore;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public static void setSerialversionuid(long serialversionuid) {
		serialVersionUID = serialversionuid;
	}

	public String getSquadra() {
		return squadra;
	}

	public void setSquadra(String squadra) {
		this.squadra = squadra;
	}

	public String getRuolo() {
		return ruolo;
	}

	public void setRuolo(String ruolo) {
		this.ruolo = ruolo;
	}

	public Integer getValore() {
		return valore;
	}

	public void setValore(Integer valore) {
		this.valore = valore;
	}

	public String getAnno() {
		return anno;
	}

	public void setAnno(String anno) {
		this.anno = anno;
	}

	public String getFoto() {
		return foto;
	}

	public void setFoto(String foto) {
		this.foto = foto;
	}

	public String getIdapi() {
		return idapi;
	}

	public void setIdapi(String idapi) {
		this.idapi = idapi;
	}

	public String getNumeroMaglia() {
		return numeroMaglia;
	}

	public void setNumeroMaglia(String numeroMaglia) {
		this.numeroMaglia = numeroMaglia;
	}

	public String getAvailabity() {
		return availabity;
	}

	public void setAvailabity(String availabity) {
		this.availabity = availabity;
	}

	public String getCampionato() {
		return campionato;
	}

	public void setCampionato(String campionato) {
		this.campionato = campionato;
	}
	
}
