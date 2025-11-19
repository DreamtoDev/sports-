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
@Table(name = "utente")
public class Utente {
	        
	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	 @Column(name="idutente")
	 private Long idutente;
	 
	 @OneToOne
	 @JoinColumn(name="iduser")
	 private User iduser;
	        
	  @Column(name="nome")
	  private String nome;
	        
	  @Column(name="cognome")
	  private String cognome;
	        
	  @Column(name="email")
	  private String email;
	  
	  @Column(name="compleanno")
	  private String compleanno;
	  
	  //formato internazionale permesso. Esempio +391234567890
	  @Column(name="telefono")
	  private String telefono;
	  
	  @Column(name="nazione")
	  private String nazione;
	  
	  @Column(name="provincia")
	  private String provincia;
	  
	  @Column(name="citta")
	  private String citta;

	public Long getIdutente() {
		return idutente;
	}

	public void setIdutente(Long idutente) {
		this.idutente = idutente;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCognome() {
		return cognome;
	}

	public void setCognome(String cognome) {
		this.cognome = cognome;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getCompleanno() {
		return compleanno;
	}

	public void setCompleanno(String compleanno) {
		this.compleanno = compleanno;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getNazione() {
		return nazione;
	}

	public void setNazione(String nazione) {
		this.nazione = nazione;
	}

	public String getProvincia() {
		return provincia;
	}

	public void setProvincia(String provincia) {
		this.provincia = provincia;
	}

	public String getCitta() {
		return citta;
	}

	public void setCitta(String citta) {
		this.citta = citta;
	}
	
	public User getIduser() {
		return iduser;
	}

	public void setIduser(User iduser) {
		this.iduser = iduser;
	}
}

