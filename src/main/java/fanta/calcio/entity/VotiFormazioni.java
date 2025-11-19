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
@Table(name = "voti_formazioni")
public class VotiFormazioni {
	
	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	 @Column(name="idformazioni")
	 private Long idformazioni;
	  

	  @Column(name = "idcalciatore1")
	  private float calciatore1;
	  
	  @Column(name = "idcalciatore2")
	  private float calciatore2;
	  
	  @Column(name = "idcalciatore3")
	  private float calciatore3;
	  
	  @Column(name = "idcalciatore4")
	  private float calciatore4;
	  
	  @Column(name = "idcalciatore5")
	  private float calciatore5;
	  
	  @Column(name = "idcalciatore6")
	  private float calciatore6;
	  
	  @Column(name = "idcalciatore7")
	  private float calciatore7;
	  
	  @Column(name = "idcalciatore8")
	  private float calciatore8;
	  
	  @Column(name = "idcalciatore9")
	  private float calciatore9;
	  
	  @Column(name = "idcalciatore10")
	  private float calciatore10;
	  
	  @Column(name = "idcalciatore11")
	  private float calciatore11;
	  
	  @Column(name = "formazione")
	  private long formazione;
	  
	  @Column(name = "giornata")
	  private int giornata;

	public Long getIdformazioni() {
		return idformazioni;
	}

	public void setIdformazioni(Long idformazioni) {
		this.idformazioni = idformazioni;
	}

	public float getCalciatore1() {
		return calciatore1;
	}

	public void setCalciatore1(float calciatore1) {
		this.calciatore1 = calciatore1;
	}

	public float getCalciatore2() {
		return calciatore2;
	}

	public void setCalciatore2(float calciatore2) {
		this.calciatore2 = calciatore2;
	}

	public float getCalciatore3() {
		return calciatore3;
	}

	public void setCalciatore3(float calciatore3) {
		this.calciatore3 = calciatore3;
	}

	public float getCalciatore4() {
		return calciatore4;
	}

	public void setCalciatore4(float calciatore4) {
		this.calciatore4 = calciatore4;
	}

	public float getCalciatore5() {
		return calciatore5;
	}

	public void setCalciatore5(float calciatore5) {
		this.calciatore5 = calciatore5;
	}

	public float getCalciatore6() {
		return calciatore6;
	}

	public void setCalciatore6(float calciatore6) {
		this.calciatore6 = calciatore6;
	}

	public float getCalciatore7() {
		return calciatore7;
	}

	public void setCalciatore7(float calciatore7) {
		this.calciatore7 = calciatore7;
	}

	public float getCalciatore8() {
		return calciatore8;
	}

	public void setCalciatore8(float calciatore8) {
		this.calciatore8 = calciatore8;
	}

	public float getCalciatore9() {
		return calciatore9;
	}

	public void setCalciatore9(float calciatore9) {
		this.calciatore9 = calciatore9;
	}

	public float getCalciatore10() {
		return calciatore10;
	}

	public void setCalciatore10(float calciatore10) {
		this.calciatore10 = calciatore10;
	}

	public float getCalciatore11() {
		return calciatore11;
	}

	public void setCalciatore11(float calciatore11) {
		this.calciatore11 = calciatore11;
	}

	public long getFormazione() {
		return formazione;
	}

	public void setFormazione(long formazione) {
		this.formazione = formazione;
	}

	public int getGiornata() {
		return giornata;
	}

	public void setGiornata(int giornata) {
		this.giornata = giornata;
	}
	
}
