package fanta.calcio.model.api;

import java.io.Serializable;

public class Player implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
    private long player_key;
    private String player_id;
    private String player_image;
    private String player_name;
    private String player_number;
    private String player_country;
    private String player_type;
    private String player_age;
    private String player_match_played;
    private String player_goals;
    private String player_yellow_cards;
    private String player_red_cards;
    private String player_injured;
    private String player_substitute_out;
    private String player_substitutes_on_bench;
    private String player_assists;
    private String player_birthdate;
    private String player_is_captain;
    private String player_shots_total;
    private String player_goals_conceded;
    private String player_fouls_committed;
    private String player_tackles;
    private String player_blocks;
    private String player_crosses_total;
    private String player_interceptions;
    private String player_clearances;
    private String player_dispossesed;
    private String player_saves;
    private String player_inside_box_saves;
    private String player_duels_total;
    private String player_duels_won;
    private String player_dribble_attempts;
    private String player_dribble_succ;
    private String player_pen_comm;
    private String player_pen_won;
    private String player_pen_scored;
    private String player_pen_missed;
    private String player_passes;
    private String player_passes_accuracy;
    private String player_key_passes;
    private String player_woordworks;
    private String player_rating;
    
	public long getPlayer_key() {
		return player_key;
	}
	public void setPlayer_key(long player_key) {
		this.player_key = player_key;
	}
	public String getPlayer_id() {
		return player_id;
	}
	public void setPlayer_id(String player_id) {
		this.player_id = player_id;
	}
	public String getPlayer_image() {
		return player_image;
	}
	public void setPlayer_image(String player_image) {
		this.player_image = player_image;
	}
	public String getPlayer_name() {
		return player_name;
	}
	public void setPlayer_name(String player_name) {
		this.player_name = player_name;
	}
	public String getPlayer_number() {
		return player_number;
	}
	public void setPlayer_number(String player_number) {
		this.player_number = player_number;
	}
	public String getPlayer_country() {
		return player_country;
	}
	public void setPlayer_country(String player_country) {
		this.player_country = player_country;
	}
	public String getPlayer_type() {
		return player_type;
	}
	public void setPlayer_type(String player_type) {
		this.player_type = player_type;
	}
	public String getPlayer_age() {
		return player_age;
	}
	public void setPlayer_age(String player_age) {
		this.player_age = player_age;
	}
	public String getPlayer_match_played() {
		return player_match_played;
	}
	public void setPlayer_match_played(String player_match_played) {
		this.player_match_played = player_match_played;
	}
	public String getPlayer_goals() {
		return player_goals;
	}
	public void setPlayer_goals(String player_goals) {
		this.player_goals = player_goals;
	}
	public String getPlayer_yellow_cards() {
		return player_yellow_cards;
	}
	public void setPlayer_yellow_cards(String player_yellow_cards) {
		this.player_yellow_cards = player_yellow_cards;
	}
	public String getPlayer_red_cards() {
		return player_red_cards;
	}
	public void setPlayer_red_cards(String player_red_cards) {
		this.player_red_cards = player_red_cards;
	}
	public String getPlayer_injured() {
		return player_injured;
	}
	public void setPlayer_injured(String player_injured) {
		this.player_injured = player_injured;
	}
	public String getPlayer_substitute_out() {
		return player_substitute_out;
	}
	public void setPlayer_substitute_out(String player_substitute_out) {
		this.player_substitute_out = player_substitute_out;
	}
	public String getPlayer_substitutes_on_bench() {
		return player_substitutes_on_bench;
	}
	public void setPlayer_substitutes_on_bench(String player_substitutes_on_bench) {
		this.player_substitutes_on_bench = player_substitutes_on_bench;
	}
	public String getPlayer_assists() {
		return player_assists;
	}
	public void setPlayer_assists(String player_assists) {
		this.player_assists = player_assists;
	}
	public String getPlayer_birthdate() {
		return player_birthdate;
	}
	public void setPlayer_birthdate(String player_birthdate) {
		this.player_birthdate = player_birthdate;
	}
	public String getPlayer_is_captain() {
		return player_is_captain;
	}
	public void setPlayer_is_captain(String player_is_captain) {
		this.player_is_captain = player_is_captain;
	}
	public String getPlayer_shots_total() {
		return player_shots_total;
	}
	public void setPlayer_shots_total(String player_shots_total) {
		this.player_shots_total = player_shots_total;
	}
	public String getPlayer_goals_conceded() {
		return player_goals_conceded;
	}
	public void setPlayer_goals_conceded(String player_goals_conceded) {
		this.player_goals_conceded = player_goals_conceded;
	}
	public String getPlayer_fouls_committed() {
		return player_fouls_committed;
	}
	public void setPlayer_fouls_committed(String player_fouls_committed) {
		this.player_fouls_committed = player_fouls_committed;
	}
	public String getPlayer_tackles() {
		return player_tackles;
	}
	public void setPlayer_tackles(String player_tackles) {
		this.player_tackles = player_tackles;
	}
	public String getPlayer_blocks() {
		return player_blocks;
	}
	public void setPlayer_blocks(String player_blocks) {
		this.player_blocks = player_blocks;
	}
	public String getPlayer_crosses_total() {
		return player_crosses_total;
	}
	public void setPlayer_crosses_total(String player_crosses_total) {
		this.player_crosses_total = player_crosses_total;
	}
	public String getPlayer_interceptions() {
		return player_interceptions;
	}
	public void setPlayer_interceptions(String player_interceptions) {
		this.player_interceptions = player_interceptions;
	}
	public String getPlayer_clearances() {
		return player_clearances;
	}
	public void setPlayer_clearances(String player_clearances) {
		this.player_clearances = player_clearances;
	}
	public String getPlayer_dispossesed() {
		return player_dispossesed;
	}
	public void setPlayer_dispossesed(String player_dispossesed) {
		this.player_dispossesed = player_dispossesed;
	}
	public String getPlayer_saves() {
		return player_saves;
	}
	public void setPlayer_saves(String player_saves) {
		this.player_saves = player_saves;
	}
	public String getPlayer_inside_box_saves() {
		return player_inside_box_saves;
	}
	public void setPlayer_inside_box_saves(String player_inside_box_saves) {
		this.player_inside_box_saves = player_inside_box_saves;
	}
	public String getPlayer_duels_total() {
		return player_duels_total;
	}
	public void setPlayer_duels_total(String player_duels_total) {
		this.player_duels_total = player_duels_total;
	}
	public String getPlayer_duels_won() {
		return player_duels_won;
	}
	public void setPlayer_duels_won(String player_duels_won) {
		this.player_duels_won = player_duels_won;
	}
	public String getPlayer_dribble_attempts() {
		return player_dribble_attempts;
	}
	public void setPlayer_dribble_attempts(String player_dribble_attempts) {
		this.player_dribble_attempts = player_dribble_attempts;
	}
	public String getPlayer_dribble_succ() {
		return player_dribble_succ;
	}
	public void setPlayer_dribble_succ(String player_dribble_succ) {
		this.player_dribble_succ = player_dribble_succ;
	}
	public String getPlayer_pen_comm() {
		return player_pen_comm;
	}
	public void setPlayer_pen_comm(String player_pen_comm) {
		this.player_pen_comm = player_pen_comm;
	}
	public String getPlayer_pen_won() {
		return player_pen_won;
	}
	public void setPlayer_pen_won(String player_pen_won) {
		this.player_pen_won = player_pen_won;
	}
	public String getPlayer_pen_scored() {
		return player_pen_scored;
	}
	public void setPlayer_pen_scored(String player_pen_scored) {
		this.player_pen_scored = player_pen_scored;
	}
	public String getPlayer_pen_missed() {
		return player_pen_missed;
	}
	public void setPlayer_pen_missed(String player_pen_missed) {
		this.player_pen_missed = player_pen_missed;
	}
	public String getPlayer_passes() {
		return player_passes;
	}
	public void setPlayer_passes(String player_passes) {
		this.player_passes = player_passes;
	}
	public String getPlayer_passes_accuracy() {
		return player_passes_accuracy;
	}
	public void setPlayer_passes_accuracy(String player_passes_accuracy) {
		this.player_passes_accuracy = player_passes_accuracy;
	}
	public String getPlayer_key_passes() {
		return player_key_passes;
	}
	public void setPlayer_key_passes(String player_key_passes) {
		this.player_key_passes = player_key_passes;
	}
	public String getPlayer_woordworks() {
		return player_woordworks;
	}
	public void setPlayer_woordworks(String player_woordworks) {
		this.player_woordworks = player_woordworks;
	}
	public String getPlayer_rating() {
		return player_rating;
	}
	public void setPlayer_rating(String player_rating) {
		this.player_rating = player_rating;
	}

}
