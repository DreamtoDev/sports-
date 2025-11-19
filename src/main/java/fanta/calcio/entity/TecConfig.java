package fanta.calcio.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "tec_config")
public class TecConfig {
	
	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	 @Column(name="idtec_config")
	 private Long idtec;
	 
	  @Column(name="key")
	  private String key;
	  
	  @Column(name="value")
	  private String value;

	public Long getIdtec() {
		return idtec;
	}

	public void setIdtec(Long idtec) {
		this.idtec = idtec;
	}

	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}
	  
	  

}
