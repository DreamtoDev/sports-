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
@Table(name = "squadre")
public class Squadre {
	
	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	 @Column(name="idsquadre")
	 private Long idsquadre;
	        
	  @Column(name="nome")
	  private String nomeSquadra;
	      
	  @OneToOne
	  @JoinColumn(name="iduser")
	  private User iduser;
	  
	  @OneToOne
	  @JoinColumn(name = "idlega")
	  private Leghe idlega;
	  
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
	  @JoinColumn(name = "idcalciatore12")
	  private Calciatore calciatore12;
	  
	  @OneToOne
	  @JoinColumn(name = "idcalciatore13")
	  private Calciatore calciatore13;
	  
	  @OneToOne
	  @JoinColumn(name = "idcalciatore14")
	  private Calciatore calciatore14;
	  
	  @OneToOne
	  @JoinColumn(name = "idcalciatore15")
	  private Calciatore calciatore15;
	  
	  @OneToOne
	  @JoinColumn(name = "idcalciatore16")
	  private Calciatore calciatore16;
	  
	  @OneToOne
	  @JoinColumn(name = "idcalciatore17")
	  private Calciatore calciatore17;
	  
	  @OneToOne
	  @JoinColumn(name = "idcalciatore18")
	  private Calciatore calciatore18;
	  
	  @OneToOne
	  @JoinColumn(name = "idcalciatore19")
	  private Calciatore calciatore19;
	  
	  @OneToOne
	  @JoinColumn(name = "idcalciatore20")
	  private Calciatore calciatore20;
	  
	  @OneToOne
	  @JoinColumn(name = "idcalciatore21")
	  private Calciatore calciatore21;
	  
	  @OneToOne
	  @JoinColumn(name = "idcalciatore22")
	  private Calciatore calciatore22;
	  
	  @OneToOne
	  @JoinColumn(name = "idcalciatore23")
	  private Calciatore calciatore23;
	  
	  @OneToOne
	  @JoinColumn(name = "idcalciatore24")
	  private Calciatore calciatore24;
	  
	  @OneToOne
	  @JoinColumn(name = "idcalciatore25")
	  private Calciatore calciatore25;
	  
	  @Column(name = "crediti")
	  private int crediti;

	public Long getIdsquadre() {
		return idsquadre;
	}

	public void setIdsquadre(Long idsquadre) {
		this.idsquadre = idsquadre;
	}

	public String getNomeSquadra() {
		return nomeSquadra;
	}

	public void setNomeSquadra(String nomeSquadra) {
		this.nomeSquadra = nomeSquadra;
	}

	public User getIduser() {
		return iduser;
	}

	public void setIduser(User iduser) {
		this.iduser = iduser;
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

	public Calciatore getCalciatore12() {
		return calciatore12;
	}

	public void setCalciatore12(Calciatore calciatore12) {
		this.calciatore12 = calciatore12;
	}

	public Calciatore getCalciatore13() {
		return calciatore13;
	}

	public void setCalciatore13(Calciatore calciatore13) {
		this.calciatore13 = calciatore13;
	}

	public Calciatore getCalciatore14() {
		return calciatore14;
	}

	public void setCalciatore14(Calciatore calciatore14) {
		this.calciatore14 = calciatore14;
	}

	public Calciatore getCalciatore15() {
		return calciatore15;
	}

	public void setCalciatore15(Calciatore calciatore15) {
		this.calciatore15 = calciatore15;
	}

	public Calciatore getCalciatore16() {
		return calciatore16;
	}

	public void setCalciatore16(Calciatore calciatore16) {
		this.calciatore16 = calciatore16;
	}

	public Calciatore getCalciatore17() {
		return calciatore17;
	}

	public void setCalciatore17(Calciatore calciatore17) {
		this.calciatore17 = calciatore17;
	}

	public Calciatore getCalciatore18() {
		return calciatore18;
	}

	public void setCalciatore18(Calciatore calciatore18) {
		this.calciatore18 = calciatore18;
	}

	public Calciatore getCalciatore19() {
		return calciatore19;
	}

	public void setCalciatore19(Calciatore calciatore19) {
		this.calciatore19 = calciatore19;
	}

	public Calciatore getCalciatore20() {
		return calciatore20;
	}

	public void setCalciatore20(Calciatore calciatore20) {
		this.calciatore20 = calciatore20;
	}

	public Calciatore getCalciatore21() {
		return calciatore21;
	}

	public void setCalciatore21(Calciatore calciatore21) {
		this.calciatore21 = calciatore21;
	}

	public Calciatore getCalciatore22() {
		return calciatore22;
	}

	public void setCalciatore22(Calciatore calciatore22) {
		this.calciatore22 = calciatore22;
	}

	public Calciatore getCalciatore23() {
		return calciatore23;
	}

	public void setCalciatore23(Calciatore calciatore23) {
		this.calciatore23 = calciatore23;
	}

	public Calciatore getCalciatore24() {
		return calciatore24;
	}

	public void setCalciatore24(Calciatore calciatore24) {
		this.calciatore24 = calciatore24;
	}

	public Calciatore getCalciatore25() {
		return calciatore25;
	}

	public void setCalciatore25(Calciatore calciatore25) {
		this.calciatore25 = calciatore25;
	}

	public Leghe getIdlega() {
		return idlega;
	}

	public void setIdlega(Leghe idlega) {
		this.idlega = idlega;
	}

	public int getCrediti() {
		return crediti;
	}

	public void setCrediti(int crediti) {
		this.crediti = crediti;
	}
	
}
