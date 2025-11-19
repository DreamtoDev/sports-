package fanta.calcio.model.api;

import java.util.List;

public class Away {
	
	private List<Object> starting_lineups;
	private List<Object> substitutes;
	private List<Object> coach;
	private List<Object> missing_players;
	
	public List<Object> getStarting_lineups() {
		return starting_lineups;
	}
	public void setStarting_lineups(List<Object> starting_lineups) {
		this.starting_lineups = starting_lineups;
	}
	public List<Object> getSubstitutes() {
		return substitutes;
	}
	public void setSubstitutes(List<Object> substitutes) {
		this.substitutes = substitutes;
	}
	public List<Object> getCoach() {
		return coach;
	}
	public void setCoach(List<Object> coach) {
		this.coach = coach;
	}
	public List<Object> getMissing_players() {
		return missing_players;
	}
	public void setMissing_players(List<Object> missing_players) {
		this.missing_players = missing_players;
	}

}
