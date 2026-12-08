package com.fantasyleague.fantasyleague.scoring;

import com.fantasyleague.fantasyleague.model.PlayerMatchStats;
import org.springframework.stereotype.Component;

@Component

public class FieldingScoringCalculator {


    private final ScoringRules rules = DefaultScoringRules.IPL_V1;

    public FieldingScoringCalculator(){

    }

    public int calculate(PlayerMatchStats stats){
        int points = 0;
        points += stats.getRunOuts() * rules.pointsPerRunOut();
        points += stats.getStumpings() * rules.pointsPerStumping();
        points += stats.getCatches() * rules.pointsPerCatch();

        return points;
    }



}
