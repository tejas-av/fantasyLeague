package com.fantasyleague.fantasyleague.scoring;
import com.fantasyleague.fantasyleague.model.PlayerMatchStats;
import org.springframework.stereotype.Component;

@Component

public class BattingScoringCalculator {


    private final ScoringRules rules = DefaultScoringRules.IPL_V1;


    public BattingScoringCalculator(){

    }

    public int calculate(PlayerMatchStats stats){

        int points = 0;
        points = stats.getRuns() * rules.pointsPerRun();

        return points;
    }


}
