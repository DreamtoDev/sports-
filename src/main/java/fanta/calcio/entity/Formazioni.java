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
@Table(name = "formazioni")
public class Formazioni {
	
	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	 @Column(name="idformazioni")
	 private Long idformazioni;
	 
	 @OneToOne
	 @JoinColumn(name = "idsquadre")
	 private Squadre squadre;
	  
	  @OneToOne
	  @JoinColumn(name = "idcalciatore1")
	  private Calciatore calciatore1;
	  
	  @OneToOne
	  @JoinColumn(name = "idcalciatore2")
	  private Calciatore calciatore2;
	  
	  @OneToOne
	  @JoinColumn(name = "idcalciatore3")
	  private Calciatore calciatore3;
	  
	  @OneToOne
	  @JoinColumn(name = "idcalciatore4")
	  private Calciatore calciatore4;
	  
	  @OneToOne
	  @JoinColumn(name = "idcalciatore5")
	  private Calciatore calciatore5;
	  
	  @OneToOne
	  @JoinColumn(name = "idcalciatore6")
	  private Calciatore calciatore6;
	  
	  @OneToOne
	  @JoinColumn(name = "idcalciatore7")
	  private Calciatore calciatore7;
	  
	  @OneToOne
	  @JoinColumn(name = "idcalciatore8")
	  private Calciatore calciatore8;
	  
	  @OneToOne
	  @JoinColumn(name = "idcalciatore9")
	  private Calciatore calciatore9;
	  
	  @OneToOne
	  @JoinColumn(name = "idcalciatore10")
	  private Calciatore calciatore10;
	  
	  @OneToOne
	  @JoinColumn(name = "idcalciatore11")
	  private Calciatore calciatore11;
	  
	  @OneToOne
	  @JoinColumn(name = "idpanchina1")
	  private Calciatore idpanchina1;
	  
	  @OneToOne
	  @JoinColumn(name = "idpanchina2")
	  private Calciatore idpanchina2;
	  
	  @OneToOne
	  @JoinColumn(name = "idpanchina3")
	  private Calciatore idpanchina3;
	  
	  @OneToOne
	  @JoinColumn(name = "idpanchina4")
	  private Calciatore idpanchina4;
	  
	  @OneToOne
	  @JoinColumn(name = "idpanchina5")
	  private Calciatore idpanchina5;
	  
	  @OneToOne
	  @JoinColumn(name = "idpanchina6")
	  private Calciatore idpanchina6;
	  
	  @OneToOne
	  @JoinColumn(name = "idpanchina7")
	  private Calciatore idpanchina7;
	  
	  @OneToOne
	  @JoinColumn(name = "idpanchina8")
	  private Calciatore idpanchina8;
	  
	  @Column(name = "idgiornate")
	  private Long idgiornate;
	  
	  @OneToOne
	  @JoinColumn(name = "idcapitano")
	  private Calciatore idcapitano;
	  
	  @Column(name = "modulo")
	  private String modulo;
	  
	  @Column(name = "cambi")
	  private Integer cambi;

	public Long getIdformazioni() {
		return idformazioni;
	}

	public void setIdformazioni(Long idformazioni) {
		this.idformazioni = idformazioni;
	}

	public Squadre getSquadre() {
		return squadre;
	}

	public void setSquadre(Squadre squadre) {
		this.squadre = squadre;
	}

	public Long getIdgiornate() {
		return idgiornate;
	}

	public void setIdgiornate(Long idgiornate) {
		this.idgiornate = idgiornate;
	}

	public Calciatore getCalciatore1() {
		return calciatore1;
	}

	public void setCalciatore1(Calciatore calciatore1) {
		this.calciatore1 = calciatore1;
	}

	public Calciatore getCalciatore2() {
		return calciatore2;
	}

	public void setCalciatore2(Calciatore calciatore2) {
		this.calciatore2 = calciatore2;
	}

	public Calciatore getCalciatore3() {
		return calciatore3;
	}

	public void setCalciatore3(Calciatore calciatore3) {
		this.calciatore3 = calciatore3;
	}

	public Calciatore getCalciatore4() {
		return calciatore4;
	}

	public void setCalciatore4(Calciatore calciatore4) {
		this.calciatore4 = calciatore4;
	}

	public Calciatore getCalciatore5() {
		return calciatore5;
	}

	public void setCalciatore5(Calciatore calciatore5) {
		this.calciatore5 = calciatore5;
	}

	public Calciatore getCalciatore6() {
		return calciatore6;
	}

	public void setCalciatore6(Calciatore calciatore6) {
		this.calciatore6 = calciatore6;
	}

	public Calciatore getCalciatore7() {
		return calciatore7;
	}

	public void setCalciatore7(Calciatore calciatore7) {
		this.calciatore7 = calciatore7;
	}

	public Calciatore getCalciatore8() {
		return calciatore8;
	}

	public void setCalciatore8(Calciatore calciatore8) {
		this.calciatore8 = calciatore8;
	}

	public Calciatore getCalciatore9() {
		return calciatore9;
	}

	public void setCalciatore9(Calciatore calciatore9) {
		this.calciatore9 = calciatore9;
	}

	public Calciatore getCalciatore10() {
		return calciatore10;
	}

	public void setCalciatore10(Calciatore calciatore10) {
		this.calciatore10 = calciatore10;
	}

	public Calciatore getCalciatore11() {
		return calciatore11;
	}

	public void setCalciatore11(Calciatore calciatore11) {
		this.calciatore11 = calciatore11;
	}

	public Calciatore getIdpanchina1() {
		return idpanchina1;
	}

	public void setIdpanchina1(Calciatore idpanchina1) {
		this.idpanchina1 = idpanchina1;
	}

	public Calciatore getIdpanchina2() {
		return idpanchina2;
	}

	public void setIdpanchina2(Calciatore idpanchina2) {
		this.idpanchina2 = idpanchina2;
	}

	public Calciatore getIdpanchina3() {
		return idpanchina3;
	}

	public void setIdpanchina3(Calciatore idpanchina3) {
		this.idpanchina3 = idpanchina3;
	}

	public Calciatore getIdpanchina4() {
		return idpanchina4;
	}

	public void setIdpanchina4(Calciatore idpanchina4) {
		this.idpanchina4 = idpanchina4;
	}

	public Calciatore getIdpanchina5() {
		return idpanchina5;
	}

	public void setIdpanchina5(Calciatore idpanchina5) {
		this.idpanchina5 = idpanchina5;
	}

	public Calciatore getIdpanchina6() {
		return idpanchina6;
	}

	public void setIdpanchina6(Calciatore idpanchina6) {
		this.idpanchina6 = idpanchina6;
	}

	public Calciatore getIdpanchina7() {
		return idpanchina7;
	}

	public void setIdpanchina7(Calciatore idpanchina7) {
		this.idpanchina7 = idpanchina7;
	}

	public Calciatore getIdpanchina8() {
		return idpanchina8;
	}

	public void setIdpanchina8(Calciatore idpanchina8) {
		this.idpanchina8 = idpanchina8;
	}

	public Calciatore getIdcapitano() {
		return idcapitano;
	}

	public void setIdcapitano(Calciatore idcapitano) {
		this.idcapitano = idcapitano;
	}

	public String getModulo() {
		return modulo;
	}

	public void setModulo(String modulo) {
		this.modulo = modulo;
	}

	public Integer getCambi() {
		return cambi;
	}

	public void setCambi(Integer cambi) {
		this.cambi = cambi;
	}
	  
}
