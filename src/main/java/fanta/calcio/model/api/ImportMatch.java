package fanta.calcio.model.api;

import java.util.List;

public class ImportMatch {
	
	private String match_id;
	private String country_id;
	private String country_name;
	private String league_id;
	private String league_name;
	private String match_date;
	private String match_status;
	private String match_time;
	private String match_hometeam_id;
	private String match_hometeam_name;
	private String match_hometeam_score;
	private String match_awayteam_name;
	private String match_awayteam_id;
	private String match_awayteam_score;
	private String match_hometeam_halftime_score;
	private String match_awayteam_halftime_score;
	private String match_hometeam_extra_score;
	private String match_awayteam_extra_score;
	private String match_hometeam_penalty_score;
	private String match_awayteam_penalty_score;
	private String match_hometeam_ft_score;
	private String match_awayteam_ft_score;
	private String match_hometeam_system;
	private String match_awayteam_system;
	private String match_live;
	private String match_round;
	private String match_stadium;
	private String match_referee;
	private String team_home_badge;
	private String team_away_badge;
	private String league_logo;
	private String country_logo;
	private String league_year;
	private String fk_stage_key;
	private String stage_name;
	private List<Goalscorer> goalscorer;
	private List<Cards> cards;
	private Substitutions substitutions;
	private Lineup lineup;
	private List<Statistic> statistics;
	private List<Statistics1half> statistics1half;
	
	public String getMatch_id() {
		return match_id;
	}
	public void setMatch_id(String match_id) {
		this.match_id = match_id;
	}
	public String getCountry_id() {
		return country_id;
	}
	public void setCountry_id(String country_id) {
		this.country_id = country_id;
	}
	public String getCountry_name() {
		return country_name;
	}
	public void setCountry_name(String country_name) {
		this.country_name = country_name;
	}
	public String getLeague_id() {
		return league_id;
	}
	public void setLeague_id(String league_id) {
		this.league_id = league_id;
	}
	public String getLeague_name() {
		return league_name;
	}
	public void setLeague_name(String league_name) {
		this.league_name = league_name;
	}
	public String getMatch_date() {
		return match_date;
	}
	public void setMatch_date(String match_date) {
		this.match_date = match_date;
	}
	public String getMatch_status() {
		return match_status;
	}
	public void setMatch_status(String match_status) {
		this.match_status = match_status;
	}
	public String getMatch_time() {
		return match_time;
	}
	public void setMatch_time(String match_time) {
		this.match_time = match_time;
	}
	public String getMatch_hometeam_id() {
		return match_hometeam_id;
	}
	public void setMatch_hometeam_id(String match_hometeam_id) {
		this.match_hometeam_id = match_hometeam_id;
	}
	public String getMatch_hometeam_name() {
		return match_hometeam_name;
	}
	public void setMatch_hometeam_name(String match_hometeam_name) {
		this.match_hometeam_name = match_hometeam_name;
	}
	public String getMatch_hometeam_score() {
		return match_hometeam_score;
	}
	public void setMatch_hometeam_score(String match_hometeam_score) {
		this.match_hometeam_score = match_hometeam_score;
	}
	public String getMatch_awayteam_name() {
		return match_awayteam_name;
	}
	public void setMatch_awayteam_name(String match_awayteam_name) {
		this.match_awayteam_name = match_awayteam_name;
	}
	public String getMatch_awayteam_id() {
		return match_awayteam_id;
	}
	public void setMatch_awayteam_id(String match_awayteam_id) {
		this.match_awayteam_id = match_awayteam_id;
	}
	public String getMatch_awayteam_score() {
		return match_awayteam_score;
	}
	public void setMatch_awayteam_score(String match_awayteam_score) {
		this.match_awayteam_score = match_awayteam_score;
	}
	public String getMatch_hometeam_halftime_score() {
		return match_hometeam_halftime_score;
	}
	public void setMatch_hometeam_halftime_score(String match_hometeam_halftime_score) {
		this.match_hometeam_halftime_score = match_hometeam_halftime_score;
	}
	public String getMatch_awayteam_halftime_score() {
		return match_awayteam_halftime_score;
	}
	public void setMatch_awayteam_halftime_score(String match_awayteam_halftime_score) {
		this.match_awayteam_halftime_score = match_awayteam_halftime_score;
	}
	public String getMatch_hometeam_extra_score() {
		return match_hometeam_extra_score;
	}
	public void setMatch_hometeam_extra_score(String match_hometeam_extra_score) {
		this.match_hometeam_extra_score = match_hometeam_extra_score;
	}
	public String getMatch_awayteam_extra_score() {
		return match_awayteam_extra_score;
	}
	public void setMatch_awayteam_extra_score(String match_awayteam_extra_score) {
		this.match_awayteam_extra_score = match_awayteam_extra_score;
	}
	public String getMatch_hometeam_penalty_score() {
		return match_hometeam_penalty_score;
	}
	public void setMatch_hometeam_penalty_score(String match_hometeam_penalty_score) {
		this.match_hometeam_penalty_score = match_hometeam_penalty_score;
	}
	public String getMatch_awayteam_penalty_score() {
		return match_awayteam_penalty_score;
	}
	public void setMatch_awayteam_penalty_score(String match_awayteam_penalty_score) {
		this.match_awayteam_penalty_score = match_awayteam_penalty_score;
	}
	public String getMatch_hometeam_ft_score() {
		return match_hometeam_ft_score;
	}
	public void setMatch_hometeam_ft_score(String match_hometeam_ft_score) {
		this.match_hometeam_ft_score = match_hometeam_ft_score;
	}
	public String getMatch_awayteam_ft_score() {
		return match_awayteam_ft_score;
	}
	public void setMatch_awayteam_ft_score(String match_awayteam_ft_score) {
		this.match_awayteam_ft_score = match_awayteam_ft_score;
	}
	public String getMatch_hometeam_system() {
		return match_hometeam_system;
	}
	public void setMatch_hometeam_system(String match_hometeam_system) {
		this.match_hometeam_system = match_hometeam_system;
	}
	public String getMatch_awayteam_system() {
		return match_awayteam_system;
	}
	public void setMatch_awayteam_system(String match_awayteam_system) {
		this.match_awayteam_system = match_awayteam_system;
	}
	public String getMatch_live() {
		return match_live;
	}
	public void setMatch_live(String match_live) {
		this.match_live = match_live;
	}
	public String getMatch_round() {
		return match_round;
	}
	public void setMatch_round(String match_round) {
		this.match_round = match_round;
	}
	public String getMatch_stadium() {
		return match_stadium;
	}
	public void setMatch_stadium(String match_stadium) {
		this.match_stadium = match_stadium;
	}
	public String getMatch_referee() {
		return match_referee;
	}
	public void setMatch_referee(String match_referee) {
		this.match_referee = match_referee;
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
	public String getLeague_logo() {
		return league_logo;
	}
	public void setLeague_logo(String league_logo) {
		this.league_logo = league_logo;
	}
	public String getCountry_logo() {
		return country_logo;
	}
	public void setCountry_logo(String country_logo) {
		this.country_logo = country_logo;
	}
	public String getLeague_year() {
		return league_year;
	}
	public void setLeague_year(String league_year) {
		this.league_year = league_year;
	}
	public String getFk_stage_key() {
		return fk_stage_key;
	}
	public void setFk_stage_key(String fk_stage_key) {
		this.fk_stage_key = fk_stage_key;
	}
	public String getStage_name() {
		return stage_name;
	}
	public void setStage_name(String stage_name) {
		this.stage_name = stage_name;
	}
	public List<Goalscorer> getGoalscorer() {
		return goalscorer;
	}
	public void setGoalscorer(List<Goalscorer> goalscorer) {
		this.goalscorer = goalscorer;
	}
	public List<Cards> getCards() {
		return cards;
	}
	public void setCards(List<Cards> cards) {
		this.cards = cards;
	}
	public Substitutions getSubstitutions() {
		return substitutions;
	}
	public void setSubstitutions(Substitutions substitutions) {
		this.substitutions = substitutions;
	}
	public Lineup getLineup() {
		return lineup;
	}
	public void setLineup(Lineup lineup) {
		this.lineup = lineup;
	}
	public List<Statistic> getStatistics() {
		return statistics;
	}
	public void setStatistics(List<Statistic> statistics) {
		this.statistics = statistics;
	}
	public List<Statistics1half> getStatistics1half() {
		return statistics1half;
	}
	public void setStatistics1half(List<Statistics1half> statistics1half) {
		this.statistics1half = statistics1half;
	}

}
