package fanta.calcio.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "statistiche")
public class Statistiche implements Serializable  {

	private static final long serialVersionUID = 1L;
	
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name="id")
	    private Long id;
	    
	    @Column(name="playerkey")
	    private String playerkey;
	    
	    @Column(name="is_capitain")
	    private Boolean player_is_captain;
	    
	    @Column(name="player_shots_total")
	    private String player_shots_total;
	    
	    @Column(name="player_shots_on_goal")
	    private String player_shots_on_goal;
	    
	    @Column(name="player_goals")
	    private String player_goals;
	    
	    @Column(name="player_goals_conceded")
	    private String player_goals_conceded;
	    
	    @Column(name="player_minus_goals")
	    private String player_minus_goals;
	    
	    @Column(name="player_assists")
	    private String player_assists;
	    
	    @Column(name="player_offsides")
	    private String player_offsides;
	    
	    @Column(name="player_fouls_drawn")
	    private String player_fouls_drawn;
	    
	    @Column(name="player_fouls_commited")
	    private String player_fouls_commited;
	    
	    @Column(name="player_tackles")
	    private String player_tackles;
	    
	    @Column(name="player_blocks")
	    private String player_blocks;
	    
	    @Column(name="player_total_crosses")
	    private String player_total_crosses;
	    
	    @Column(name="player_acc_crosses")
	    private String player_acc_crosses;
	    
	    @Column(name="player_interceptions")
	    private String player_interceptions;
	    
	    @Column(name="player_clearances")
	    private String player_clearances;
	    
	    @Column(name="player_dispossesed")
	    private String player_dispossesed;
	    
	    @Column(name="player_saves")
	    private String player_saves;
	    
	    @Column(name="player_punches")
	    private String player_punches;
	    
	    @Column(name="player_saves_inside_box")
	    private String player_saves_inside_box;
	    
	    @Column(name="player_duels_total")
	    private String player_duels_total;
	    
	    @Column(name="player_duels_won")
	    private String player_duels_won;
	    
	    @Column(name="player_aerials_won")
	    private String player_aerials_won;
	    
	    @Column(name="player_dribble_attempts")
	    private String player_dribble_attempts;
	    
	    @Column(name="player_dribble_succ")
	    private String player_dribble_succ;
	    
	    @Column(name="player_dribbled_past")
	    private String player_dribbled_past;
	    
	    @Column(name="player_yellowcards")
	    private String player_yellowcards;
	    
	    @Column(name="player_redcards")
	    private String player_redcards;
	    
	    @Column(name="player_pen_score")
	    private String player_pen_score;
	    
	    @Column(name="player_pen_miss")
	    private String player_pen_miss;
	    
	    @Column(name="player_pen_save")
	    private String player_pen_save;
	    
	    @Column(name="player_pen_committed")
	    private String player_pen_committed;
	    
	    @Column(name="player_pen_won")
	    private String player_pen_won;
	    
	    @Column(name="player_hit_woodwork")
	    private String player_hit_woodwork;
	    
	    @Column(name="player_passes")
	    private String player_passes;
	    
	    @Column(name="player_passes_acc")
	    private String player_passes_acc;
	    
	    @Column(name="player_key_passes")
	    private String player_key_passes;
	    
	    @Column(name="player_minutes_played")
	    private String player_minutes_played;
	    
	    @Column(name="player_rating")
	    private String player_rating;
	    
	    @Column(name="matchid")
	    private String matchid;

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getPlayer_key() {
			return playerkey;
		}

		public void setPlayer_key(String playerkey) {
			this.playerkey = playerkey;
		}

		public Boolean getPlayer_is_captain() {
			return player_is_captain;
		}

		public void setPlayer_is_captain(Boolean player_is_captain) {
			this.player_is_captain = player_is_captain;
		}

		public String getPlayer_shots_total() {
			return player_shots_total;
		}

		public void setPlayer_shots_total(String player_shots_total) {
			this.player_shots_total = player_shots_total;
		}

		public String getPlayer_shots_on_goal() {
			return player_shots_on_goal;
		}

		public void setPlayer_shots_on_goal(String player_shots_on_goal) {
			this.player_shots_on_goal = player_shots_on_goal;
		}

		public String getPlayer_goals() {
			return player_goals;
		}

		public void setPlayer_goals(String player_goals) {
			this.player_goals = player_goals;
		}

		public String getPlayer_goals_conceded() {
			return player_goals_conceded;
		}

		public void setPlayer_goals_conceded(String player_goals_conceded) {
			this.player_goals_conceded = player_goals_conceded;
		}

		public String getPlayer_minus_goals() {
			return player_minus_goals;
		}

		public void setPlayer_minus_goals(String player_minus_goals) {
			this.player_minus_goals = player_minus_goals;
		}

		public String getPlayer_assists() {
			return player_assists;
		}

		public void setPlayer_assists(String player_assists) {
			this.player_assists = player_assists;
		}

		public String getPlayer_offsides() {
			return player_offsides;
		}

		public void setPlayer_offsides(String player_offsides) {
			this.player_offsides = player_offsides;
		}

		public String getPlayer_fouls_drawn() {
			return player_fouls_drawn;
		}

		public void setPlayer_fouls_drawn(String player_fouls_drawn) {
			this.player_fouls_drawn = player_fouls_drawn;
		}

		public String getPlayer_fouls_commited() {
			return player_fouls_commited;
		}

		public void setPlayer_fouls_commited(String player_fouls_commited) {
			this.player_fouls_commited = player_fouls_commited;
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

		public String getPlayer_total_crosses() {
			return player_total_crosses;
		}

		public void setPlayer_total_crosses(String player_total_crosses) {
			this.player_total_crosses = player_total_crosses;
		}

		public String getPlayer_acc_crosses() {
			return player_acc_crosses;
		}

		public void setPlayer_acc_crosses(String player_acc_crosses) {
			this.player_acc_crosses = player_acc_crosses;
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

		public String getPlayer_punches() {
			return player_punches;
		}

		public void setPlayer_punches(String player_punches) {
			this.player_punches = player_punches;
		}

		public String getPlayer_saves_inside_box() {
			return player_saves_inside_box;
		}

		public void setPlayer_saves_inside_box(String player_saves_inside_box) {
			this.player_saves_inside_box = player_saves_inside_box;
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

		public String getPlayer_aerials_won() {
			return player_aerials_won;
		}

		public void setPlayer_aerials_won(String player_aerials_won) {
			this.player_aerials_won = player_aerials_won;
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

		public String getPlayer_dribbled_past() {
			return player_dribbled_past;
		}

		public void setPlayer_dribbled_past(String player_dribbled_past) {
			this.player_dribbled_past = player_dribbled_past;
		}

		public String getPlayer_yellowcards() {
			return player_yellowcards;
		}

		public void setPlayer_yellowcards(String player_yellowcards) {
			this.player_yellowcards = player_yellowcards;
		}

		public String getPlayer_redcards() {
			return player_redcards;
		}

		public void setPlayer_redcards(String player_redcards) {
			this.player_redcards = player_redcards;
		}

		public String getPlayer_pen_score() {
			return player_pen_score;
		}

		public void setPlayer_pen_score(String player_pen_score) {
			this.player_pen_score = player_pen_score;
		}

		public String getPlayer_pen_miss() {
			return player_pen_miss;
		}

		public void setPlayer_pen_miss(String player_pen_miss) {
			this.player_pen_miss = player_pen_miss;
		}

		public String getPlayer_pen_save() {
			return player_pen_save;
		}

		public void setPlayer_pen_save(String player_pen_save) {
			this.player_pen_save = player_pen_save;
		}

		public String getPlayer_pen_committed() {
			return player_pen_committed;
		}

		public void setPlayer_pen_committed(String player_pen_committed) {
			this.player_pen_committed = player_pen_committed;
		}

		public String getPlayer_pen_won() {
			return player_pen_won;
		}

		public void setPlayer_pen_won(String player_pen_won) {
			this.player_pen_won = player_pen_won;
		}

		public String getPlayer_hit_woodwork() {
			return player_hit_woodwork;
		}

		public void setPlayer_hit_woodwork(String player_hit_woodwork) {
			this.player_hit_woodwork = player_hit_woodwork;
		}

		public String getPlayer_passes() {
			return player_passes;
		}

		public void setPlayer_passes(String player_passes) {
			this.player_passes = player_passes;
		}

		public String getPlayer_passes_acc() {
			return player_passes_acc;
		}

		public void setPlayer_passes_acc(String player_passes_acc) {
			this.player_passes_acc = player_passes_acc;
		}

		public String getPlayer_key_passes() {
			return player_key_passes;
		}

		public void setPlayer_key_passes(String player_key_passes) {
			this.player_key_passes = player_key_passes;
		}

		public String getPlayer_minutes_played() {
			return player_minutes_played;
		}

		public void setPlayer_minutes_played(String player_minutes_played) {
			this.player_minutes_played = player_minutes_played;
		}

		public String getPlayer_rating() {
			return player_rating;
		}

		public void setPlayer_rating(String player_rating) {
			this.player_rating = player_rating;
		}

		public String getMatch_id() {
			return matchid;
		}

		public void setMatch_id(String matchid) {
			this.matchid = matchid;
		}

}
