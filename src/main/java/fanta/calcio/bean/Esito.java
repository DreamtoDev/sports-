package fanta.calcio.bean;

import java.io.Serializable;

public class Esito implements Serializable {


	private static final long serialVersionUID = 1L;

	private Boolean esito;
	
	private Integer id;
	
	private String message;

	public Boolean getEsito() {
		return esito;
	}

	public void setEsito(Boolean esito) {
		this.esito = esito;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}
	
	
}
