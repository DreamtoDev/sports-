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
@Table(name = "leghe")
public class Leghe {
	
	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	 @Column(name="id")
	 private Long id;
	 
	 @Column(name = "name")
	 private String name;
	 
	 @Column(name = "tipo")
	 private String tipo;
	  
	 @Column(name = "durata")
	 private Integer durata;
	  
	 @Column(name = "numgiocatori")
	 private Integer numgiocatori;
	  
	 //@OneToOne
	 @Column(name = "idcreatore")
	 private Long idcreatore;
	 
	 @Column(name = "stato")
	 private String stato;
	 
	 @Column(name = "partecipanti")
	 private Integer partecipanti;
	 
	 @Column(name = "giornatacorrente")
	 private Integer giornataCorrente;
	 
	 @Column(name = "live")
	 private Boolean live;

     @Column(name = "amount")
     private Double amount;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public Integer getDurata() {
		return durata;
	}

	public void setDurata(Integer durata) {
		this.durata = durata;
	}

	public Integer getNumgiocatori() {
		return numgiocatori;
	}

	public void setNumgiocatori(Integer numgiocatori) {
		this.numgiocatori = numgiocatori;
	}

	public Long getIdcreatore() {
		return idcreatore;
	}

	public void setIdcreatore(Long idcreatore) {
		this.idcreatore = idcreatore;
	}

	public String getStato() {
		return stato;
	}

	public void setStato(String stato) {
		this.stato = stato;
	}

	public Integer getPartecipanti() {
		return partecipanti;
	}

	public void setPartecipanti(Integer partecipanti) {
		this.partecipanti = partecipanti;
	}

	public Integer getGiornataCorrente() {
		return giornataCorrente;
	}

	public void setGiornataCorrente(Integer giornataCorrente) {
		this.giornataCorrente = giornataCorrente;
	}

	public Boolean getLive() {
		return live;
	}

	public void setLive(Boolean live) {
		this.live = live;
	}

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

}
