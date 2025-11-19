package fanta.calcio.model;

public class RequestLeghe {
	
	 private Long id;
	 private String name;
	 private String tipo;
	 private Integer durata;
	 private Integer numgiocatori;
	 private Long idcreatore;
	 private String stato;
	 private Integer partecipanti;
	 private Double amount;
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
    public Double getAmount() {
        return amount;
    }
    public void setAmount(Double amount) {
        this.amount = amount;
    }

}
