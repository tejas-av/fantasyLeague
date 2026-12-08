package com.fantasyleague.fantasyleague.scoring;

import com.fantasyleague.fantasyleague.model.PlayerMatchStats;
import org.springframework.stereotype.Component;

@Component

public class BowlingScoringCalculator {

    public BowlingScoringCalculator(){

    }

    private final ScoringRules rules = DefaultScoringRules.IPL_V1;

    public int calculate(PlayerMatchStats stats){
        int points = 0;
        points += stats.getWickets() * rules.pointsPerWicket();
        points += stats.getMaidens() * rules.pointsPerMaiden();

        return points;
    }

}
