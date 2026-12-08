package com.fantasyleague.fantasyleague.scoring;

public record ScoringRules(
        int pointsPerRun,
        int pointsPerWicket,
        int pointsPerCatch,
        int pointsPerRunOut,
        int pointsPerMaiden,
        int pointsPerStumping,
        int playerOfTheMatchBonus,
        int fiftyRunBonus,
        int hundredRunBonus,
        int hundredAndFiftyRunBonus,
        int twoHundredRunBonus,
        int threeWicketBonus,
        int fourWicketBonus,
        int fiveWicketBonus,
        int tenWicketBonus,
        int lowStrikeRatePenalty,
        int highStrikeRateBonus,
        int veryHighStrikeRateBonus,
        int poorEconomyPenalty,
        int goodEconomyBonus,
        int excellentEconomyBonus
) {
}
