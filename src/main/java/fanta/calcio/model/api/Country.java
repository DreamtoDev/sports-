package fanta.calcio.model.api;

import java.io.Serializable;

public class Country implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
    private String countryId;
    private String countryName;
    private String countryLogo;
    
	public String getCountryId() {
		return countryId;
	}
	public void setCountryId(String countryId) {
		this.countryId = countryId;
	}
	public String getCountryName() {
		return countryName;
	}
	public void setCountryName(String countryName) {
		this.countryName = countryName;
	}
	public String getCountryLogo() {
		return countryLogo;
	}
	public void setCountryLogo(String countryLogo) {
		this.countryLogo = countryLogo;
	}
    
    

}
