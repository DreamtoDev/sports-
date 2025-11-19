package fanta.calcio.entity;
import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.Id;

@Entity(name = "VotiId")
public class VotiId implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	private Long roundnumber;
	
	@Id
	private Long idcalciatore;
	
	public Long getRoundnumber() {
		return roundnumber;
	}
	
	public VotiId() {}
	
	public VotiId(Long roundnumber, Long idcalciatore) {
		super();
		this.roundnumber = roundnumber;
		this.idcalciatore = idcalciatore;
	}

	public void setRoundnumber(Long roundnumber) {
		this.roundnumber = roundnumber;
	}
	
	public Long getIdcalciatore() {
		return idcalciatore;
	}
	
	public void setIdcalciatore(Long idcalciatore) {
		this.idcalciatore = idcalciatore;
	}
	 
	 
}