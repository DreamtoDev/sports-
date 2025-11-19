package fanta.calcio.model.api;

import java.sql.Date;

public class ImportPartite {
	
	   String match_id;

	   Date match_date;

	   String match_time;

	   String match_hometeam_name;

	   String match_awayteam_name;

	   String team_home_badge;

	   String team_away_badge;
	   
	   String match_round;

	public String getMatch_id() {
		return match_id;
	}

	public void setMatch_id(String match_id) {
		this.match_id = match_id;
	}

	public Date getMatch_date() {
		return match_date;
	}

	public void setMatch_date(Date match_date) {
		this.match_date = match_date;
	}

	public String getMatch_time() {
		return match_time;
	}

	public void setMatch_time(String match_time) {
		this.match_time = match_time;
	}

	public String getMatch_hometeam_name() {
		return match_hometeam_name;
	}

	public void setMatch_hometeam_name(String match_hometeam_name) {
		this.match_hometeam_name = match_hometeam_name;
	}

	public String getMatch_awayteam_name() {
		return match_awayteam_name;
	}

	public void setMatch_awayteam_name(String match_awayteam_name) {
		this.match_awayteam_name = match_awayteam_name;
	}

	public String getTeam_home_badge() {
		return team_home_badge;
	}

	public void setTeam_home_badge(String team_home_badge) {
		this.team_home_badge = team_home_badge;
	}

	public String getTeam_away_badge() {
		return team_away_badge;
	}

	public void setTeam_away_badge(String team_away_badge) {
		this.team_away_badge = team_away_badge;
	}

	public String getMatch_round() {
		return match_round;
	}

	public void setMatch_round(String match_round) {
		this.match_round = match_round;
	}

	   
}
