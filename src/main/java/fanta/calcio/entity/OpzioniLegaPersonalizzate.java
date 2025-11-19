package fanta.calcio.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "opzionilegapersonalizzate")
public class OpzioniLegaPersonalizzate {
	
	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	 @Column(name="idlega")
	 private Long idlega;
	 
	 @Column(name = "descrizione")
	 private String descrizione;

	 
	 @Column(name = "uno")
	 private String uno;
	 
	 @Column(name = "due")
	 private String due;
	 
	 @Column(name = "tre")
	 private String tre;
	 
	 @Column(name = "quattro")
	 private String quattro;
	 
	 @Column(name = "cinque")
	 private String cinque;
	 
	 @Column(name = "sei")
	 private String sei;
	 
	 @Column(name = "sette")
	 private String sette;
	 
	 @Column(name = "otto")
	 private String otto;
	 
	 @Column(name = "nove")
	 private String nove;
	 
	 @Column(name = "dieci")
	 private String dieci;
	 
	 @Column(name = "undici")
	 private String undici;
	 
	 @Column(name = "dodici")
	 private String dodici;
	 
	 @Column(name = "tredici")
	 private String tredici;
	 
	 @Column(name = "quattordici")
	 private String quattordici;
	 
	 @Column(name = "quindici")
	 private String quindici;
	 
	 @Column(name = "sedici")
	 private String sedici;
	 
	 @Column(name = "diciassette")
	 private String diciassette;
	 
	 @Column(name = "diciotto")
	 private String diciotto;
	 
	 @Column(name = "diciannove")
	 private String diciannove;
	 
	 @Column(name = "venti")
	 private String venti;
	 
	 @Column(name = "ventuno")
	 private String ventuno;
	 
	 @Column(name = "ventidue")
	 private String ventidue;
	 
	 @Column(name = "ventitre")
	 private String ventitre;
	 
	 @Column(name = "ventiquattro")
	 private String ventiquattro;
	 
	 @Column(name = "venticinque")
	 private String venticinque;
	 
	 @Column(name = "ventisei")
	 private String ventisei;
	 
	 @Column(name = "ventisette")
	 private String ventisette;
	 
	 @Column(name = "ventotto")
	 private String ventotto;
	 
	 @Column(name = "ventinove")
	 private String ventinove;
	 
	 @Column(name = "trenta")
	 private String trenta;
	 
	 @Column(name = "trentuno")
	 private String trentuno;
	 
	 @Column(name = "trentadue")
	 private String trentadue;
	 
	 @Column(name = "trentatre")
	 private String trentatre;
	 
	 @Column(name = "trentaquattro")
	 private String trentaquattro;
	 
	 @Column(name = "trentacinque")
	 private String trentacinque;
	 
	 @Column(name = "trentasei")
	 private String trentasei;
	 
	 @Column(name = "trentasette")
	 private String trentasette;
	 
	 @Column(name = "crediti")
	 private int crediti;

	public Long getIdlega() {
		return idlega;
	}

	public void setIdlega(Long idlega) {
		this.idlega = idlega;
	}

	public String getDescrizione() {
		return descrizione;
	}

	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}

	public String getUno() {
		return uno;
	}

	public void setUno(String uno) {
		this.uno = uno;
	}

	public String getDue() {
		return due;
	}

	public void setDue(String due) {
		this.due = due;
	}

	public String getTre() {
		return tre;
	}

	public void setTre(String tre) {
		this.tre = tre;
	}

	public String getQuattro() {
		return quattro;
	}

	public void setQuattro(String quattro) {
		this.quattro = quattro;
	}

	public String getCinque() {
		return cinque;
	}

	public void setCinque(String cinque) {
		this.cinque = cinque;
	}

	public String getSei() {
		return sei;
	}

	public void setSei(String sei) {
		this.sei = sei;
	}

	public String getSette() {
		return sette;
	}

	public void setSette(String sette) {
		this.sette = sette;
	}

	public String getOtto() {
		return otto;
	}

	public void setOtto(String otto) {
		this.otto = otto;
	}

	public String getNove() {
		return nove;
	}

	public void setNove(String nove) {
		this.nove = nove;
	}

	public String getDieci() {
		return dieci;
	}

	public void setDieci(String dieci) {
		this.dieci = dieci;
	}

	public String getUndici() {
		return undici;
	}

	public void setUndici(String undici) {
		this.undici = undici;
	}

	public String getDodici() {
		return dodici;
	}

	public void setDodici(String dodici) {
		this.dodici = dodici;
	}

	public String getTredici() {
		return tredici;
	}

	public void setTredici(String tredici) {
		this.tredici = tredici;
	}

	public String getQuattordici() {
		return quattordici;
	}

	public void setQuattordici(String quattordici) {
		this.quattordici = quattordici;
	}

	public String getQuindici() {
		return quindici;
	}

	public void setQuindici(String quindici) {
		this.quindici = quindici;
	}

	public String getSedici() {
		return sedici;
	}

	public void setSedici(String sedici) {
		this.sedici = sedici;
	}

	public String getDiciassette() {
		return diciassette;
	}

	public void setDiciassette(String diciassette) {
		this.diciassette = diciassette;
	}

	public String getDiciotto() {
		return diciotto;
	}

	public void setDiciotto(String diciotto) {
		this.diciotto = diciotto;
	}

	public String getDiciannove() {
		return diciannove;
	}

	public void setDiciannove(String diciannove) {
		this.diciannove = diciannove;
	}

	public String getVenti() {
		return venti;
	}

	public void setVenti(String venti) {
		this.venti = venti;
	}

	public String getVentuno() {
		return ventuno;
	}

	public void setVentuno(String ventuno) {
		this.ventuno = ventuno;
	}

	public String getVentidue() {
		return ventidue;
	}

	public void setVentidue(String ventidue) {
		this.ventidue = ventidue;
	}

	public String getVentitre() {
		return ventitre;
	}

	public void setVentitre(String ventitre) {
		this.ventitre = ventitre;
	}

	public String getVentiquattro() {
		return ventiquattro;
	}

	public void setVentiquattro(String ventiquattro) {
		this.ventiquattro = ventiquattro;
	}

	public String getVenticinque() {
		return venticinque;
	}

	public void setVenticinque(String venticinque) {
		this.venticinque = venticinque;
	}

	public String getVentisei() {
		return ventisei;
	}

	public void setVentisei(String ventisei) {
		this.ventisei = ventisei;
	}

	public String getVentisette() {
		return ventisette;
	}

	public void setVentisette(String ventisette) {
		this.ventisette = ventisette;
	}

	public String getVentotto() {
		return ventotto;
	}

	public void setVentotto(String ventotto) {
		this.ventotto = ventotto;
	}

	public String getVentinove() {
		return ventinove;
	}

	public void setVentinove(String ventinove) {
		this.ventinove = ventinove;
	}

	public String getTrenta() {
		return trenta;
	}

	public void setTrenta(String trenta) {
		this.trenta = trenta;
	}

	public String getTrentuno() {
		return trentuno;
	}

	public void setTrentuno(String trentuno) {
		this.trentuno = trentuno;
	}

	public String getTrentadue() {
		return trentadue;
	}

	public void setTrentadue(String trentadue) {
		this.trentadue = trentadue;
	}

	public String getTrentatre() {
		return trentatre;
	}

	public void setTrentatre(String trentatre) {
		this.trentatre = trentatre;
	}

	public String getTrentaquattro() {
		return trentaquattro;
	}

	public void setTrentaquattro(String trentaquattro) {
		this.trentaquattro = trentaquattro;
	}

	public String getTrentacinque() {
		return trentacinque;
	}

	public void setTrentacinque(String trentacinque) {
		this.trentacinque = trentacinque;
	}

	public String getTrentasei() {
		return trentasei;
	}

	public void setTrentasei(String trentasei) {
		this.trentasei = trentasei;
	}

	public String getTrentasette() {
		return trentasette;
	}

	public void setTrentasette(String trentasette) {
		this.trentasette = trentasette;
	}

	public int getCrediti() {
		return crediti;
	}

	public void setCrediti(int crediti) {
		this.crediti = crediti;
	}
	 
}
