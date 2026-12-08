package com.fantasyleague.fantasyleague.scoring;

import com.fantasyleague.fantasyleague.model.PlayerMatchStats;
import org.springframework.stereotype.Component;

@Component

public class BonusScoringCalculator {

    private final ScoringRules rules = DefaultScoringRules.IPL_V1;

    public BonusScoringCalculator(){

    }

    public int calculate(PlayerMatchStats stats){

        int points = 0;

        if(stats.getRuns() >= 50){
            points = points + rules.fiftyRunBonus();
        }
        if(stats.getRuns() >= 100){
            points = points + rules.hundredRunBonus();
        }
        if(stats.getRuns() >= 150){
            points = points + rules.hundredAndFiftyRunBonus();
        }
        if(stats.getRuns() >= 200){
            points = points + rules.twoHundredRunBonus();
        }
        if(stats.isPlayerOfTheMatch()){
            points = points + rules.playerOfTheMatchBonus();
        }
        if(stats.getWickets() >= 3){
            points = points + rules.threeWicketBonus();
        }

        if(stats.getWickets() >= 4){
            points = points + rules.fourWicketBonus();
        }

        if(stats.getWickets()>=5){
            points = points + rules.fiveWicketBonus();
        }
        if (stats.getWickets() >= 10) {
            points += rules.tenWicketBonus();
        }
        if (stats.getBallsFaced() >= 10) {
            double strikeRate =
                    stats.getRuns() * 100.0 / stats.getBallsFaced();

            if (strikeRate < 100) {
                points += rules.lowStrikeRatePenalty();
            } else if (strikeRate >= 200) {
                points += rules.veryHighStrikeRateBonus();
            } else if (strikeRate >= 150) {
                points += rules.highStrikeRateBonus();
            }
        }

        if (stats.getBallsBowled() >= 6) {
            double economy =
                    stats.getRunsConceded() / (stats.getBallsBowled() / 6.0);

            if (economy > 10) {
                points += rules.poorEconomyPenalty();
            } else if (economy < 6) {
                points += rules.excellentEconomyBonus();
            } else if (economy < 8) {
                points += rules.goodEconomyBonus();
            }
        }
        return points;
    }
}

