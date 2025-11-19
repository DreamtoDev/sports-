package fanta.calcio.model.api;

import java.util.List;

public class ImportStatistic {

	private List<PlayerStatistic> player_statistics;
	private List<Statistic> statistics;
	private List<Statistics1half> statistics_1half;
	

	public List<Statistic> getStatistics() {
		return statistics;
	}
	public void setStatistics(List<Statistic> statistics) {
		this.statistics = statistics;
	}

	public List<PlayerStatistic> getPlayer_statistics() {
		return player_statistics;
	}
	public void setPlayer_statistics(List<PlayerStatistic> player_statistics) {
		this.player_statistics = player_statistics;
	}
	public List<Statistics1half> getStatistics_1half() {
		return statistics_1half;
	}
	public void setStatistics_1half(List<Statistics1half> statistics_1half) {
		this.statistics_1half = statistics_1half;
	}
	
	
}
