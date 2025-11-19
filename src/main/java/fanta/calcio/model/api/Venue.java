package fanta.calcio.model.api;

import java.io.Serializable;

public class Venue implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
    private String venue_name;
    private String venue_address;
    private String venue_city;
    private String venue_capacity;
    private String venue_surface;
	public String getVenue_name() {
		return venue_name;
	}
	public void setVenue_name(String venue_name) {
		this.venue_name = venue_name;
	}
	public String getVenue_address() {
		return venue_address;
	}
	public void setVenue_address(String venue_address) {
		this.venue_address = venue_address;
	}
	public String getVenue_city() {
		return venue_city;
	}
	public void setVenue_city(String venue_city) {
		this.venue_city = venue_city;
	}
	public String getVenue_capacity() {
		return venue_capacity;
	}
	public void setVenue_capacity(String venue_capacity) {
		this.venue_capacity = venue_capacity;
	}
	public String getVenue_surface() {
		return venue_surface;
	}
	public void setVenue_surface(String venue_surface) {
		this.venue_surface = venue_surface;
	}
    

}
