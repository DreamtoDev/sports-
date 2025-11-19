package fanta.calcio.model.api;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ImportGiocatori implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
    private String team_key;
    private String team_name;
    private String team_country;
    private String team_founded;
    private String team_badge;
    private Venue venue;
    private List<Player> players = new ArrayList<Player>();
    private List<Coach> coaches = new ArrayList<Coach>();
	public String getTeam_key() {
		return team_key;
	}
	public void setTeam_key(String team_key) {
		this.team_key = team_key;
	}
	public String getTeam_name() {
		return team_name;
	}
	public void setTeam_name(String team_name) {
		this.team_name = team_name;
	}
	public String getTeam_country() {
		return team_country;
	}
	public void setTeam_country(String team_country) {
		this.team_country = team_country;
	}
	public String getTeam_founded() {
		return team_founded;
	}
	public void setTeam_founded(String team_founded) {
		this.team_founded = team_founded;
	}
	public String getTeam_badge() {
		return team_badge;
	}
	public void setTeam_badge(String team_badge) {
		this.team_badge = team_badge;
	}
	public Venue getVenue() {
		return venue;
	}
	public void setVenue(Venue venue) {
		this.venue = venue;
	}
	public List<Player> getPlayers() {
		return players;
	}
	public void setPlayers(List<Player> players) {
		this.players = players;
	}
	public List<Coach> getCoaches() {
		return coaches;
	}
	public void setCoaches(List<Coach> coaches) {
		this.coaches = coaches;
	}

}
