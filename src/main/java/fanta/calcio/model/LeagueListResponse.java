package fanta.calcio.model;

import fanta.calcio.entity.Leghe;
import java.util.List;

public class LeagueListResponse {
    private List<Leghe> gratuite;    
    private List<Leghe> aPagamenti;  

    public LeagueListResponse(List<Leghe> gratuite, List<Leghe> aPagamenti) {
        this.gratuite = gratuite;
        this.aPagamenti = aPagamenti;
    }

    public List<Leghe> getGratuite() { return gratuite; }
    public List<Leghe> getAPagamenti() { return aPagamenti; }
}