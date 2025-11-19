package fanta.calcio.entity;


import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;

@Entity
@IdClass(user_leghe.class)
public class user_leghe implements Serializable  {
	
	private static final long serialVersionUID = 1L;
	
	 @Id
	 private Integer user_id;
	 
	 @Id
	 private Integer leghe_id;
	 
	public user_leghe() {}
		
	public user_leghe(Integer user_id, Integer leghe_id) {
		super();
		this.user_id = user_id;
		this.leghe_id = leghe_id;
	}

	public Integer getUser_id() {
		return user_id;
	}

	public void setUser_id(Integer user_id) {
		this.user_id = user_id;
	}

	public Integer getLeghe_id() {
		return leghe_id;
	}

	public void setLeghe_id(Integer leghe_id) {
		this.leghe_id = leghe_id;
	}


	 

}
