package com.fantasyleague.fantasyleague.scoring;

import com.fantasyleague.fantasyleague.model.PlayerMatchStats;
import org.springframework.stereotype.Service;

@Service

public class FantasyScoringService {

    private final ScoringRules rules;
    private final BattingScoringCalculator battingScoringCalculator;
    private final BowlingScoringCalculator bowlingScoringCalculator;
    private final FieldingScoringCalculator fieldingScoringCalculator;
    private final BonusScoringCalculator bonusScoringCalculator;

    public FantasyScoringService(ScoringRules rules, BattingScoringCalculator battingScoringCalculator,
    BowlingScoringCalculator bowlingScoringCalculator,FieldingScoringCalculator fieldingScoringCalculator,BonusScoringCalculator bonusScoringCalculator){
        this.rules = rules;
        this.battingScoringCalculator = battingScoringCalculator;
        this.bowlingScoringCalculator = bowlingScoringCalculator;
        this.fieldingScoringCalculator = fieldingScoringCalculator;
        this.bonusScoringCalculator = bonusScoringCalculator;
    }

    public int calculatePoints(PlayerMatchStats stats) {
        int points = 0;

        int battingPoints = battingScoringCalculator.calculate(stats);
        int bowlingPoints = bowlingScoringCalculator.calculate(stats);
        int fieldingPoints = fieldingScoringCalculator.calculate(stats);
        int bonusPoints = bonusScoringCalculator.calculate(stats);

        points = battingPoints + bowlingPoints + fieldingPoints + bonusPoints;
        return points;
    }
}