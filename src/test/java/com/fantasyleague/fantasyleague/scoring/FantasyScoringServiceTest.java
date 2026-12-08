package com.fantasyleague.fantasyleague.scoring;

import com.fantasyleague.fantasyleague.model.PlayerMatchStats;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FantasyScoringServiceTest {

    private final ScoringRules rules = DefaultScoringRules.IPL_V1;
    private final BattingScoringCalculator battingScoringCalculator = new BattingScoringCalculator();
    private final BowlingScoringCalculator bowlingScoringCalculator = new BowlingScoringCalculator();
    private final FieldingScoringCalculator fieldingScoringCalculator = new FieldingScoringCalculator();
    private final BonusScoringCalculator bonusScoringCalculator = new BonusScoringCalculator();
    private final FantasyScoringService service =
            new FantasyScoringService(rules,battingScoringCalculator,bowlingScoringCalculator,fieldingScoringCalculator,bonusScoringCalculator);


    // ---------------------------------------------------
    // BASIC SCORING
    // ---------------------------------------------------

    @Test
    void shouldCalculateBasicFantasyPoints() {

        PlayerMatchStats stats = new PlayerMatchStats(
                42,     // runs
                0,      // ballsFaced
                2,      // wickets
                0,      // ballsBowled
                0,      // runsConceded
                1,      // catches
                1,      // maidens
                1,      // runOuts
                0,      // stumpings
                true    // playerOfTheMatch
        );

        int points = service.calculatePoints(stats);

        // 42 runs
        // 50 wickets points
        // 8 catch
        // 6 maiden
        // 12 run-out
        // 20 POTM
        assertEquals(138, points);
    }


    // ---------------------------------------------------
    // BATTING MILESTONES
    // ---------------------------------------------------

    @Test
    void shouldNotGiveFiftyBonusFor49Runs() {

        PlayerMatchStats stats = new PlayerMatchStats(
                49,
                0,
                0,
                0,
                0,
                0,
                0,
                0,
                0,
                false
        );

        assertEquals(49, service.calculatePoints(stats));
    }


    @Test
    void shouldGiveFiftyBonusAt50Runs() {

        PlayerMatchStats stats = new PlayerMatchStats(
                50,
                0,
                0,
                0,
                0,
                0,
                0,
                0,
                0,
                false
        );

        assertEquals(55, service.calculatePoints(stats));
    }


    @Test
    void shouldGiveFiftyAndHundredBonusesAt100Runs() {

        PlayerMatchStats stats = new PlayerMatchStats(
                100,
                0,
                0,
                0,
                0,
                0,
                0,
                0,
                0,
                false
        );

        assertEquals(115, service.calculatePoints(stats));
    }


    @Test
    void shouldGiveBonusesUpTo150Runs() {

        PlayerMatchStats stats = new PlayerMatchStats(
                150,
                0,
                0,
                0,
                0,
                0,
                0,
                0,
                0,
                false
        );

        // 150 + 5 + 10 + 20
        assertEquals(185, service.calculatePoints(stats));
    }


    @Test
    void shouldGiveBonusesUpTo200Runs() {

        PlayerMatchStats stats = new PlayerMatchStats(
                200,
                0,
                0,
                0,
                0,
                0,
                0,
                0,
                0,
                false
        );

        // 200 + 5 + 10 + 20 + 50
        assertEquals(285, service.calculatePoints(stats));
    }


    // ---------------------------------------------------
    // WICKET MILESTONES
    // ---------------------------------------------------

    @Test
    void shouldNotGiveWicketBonusForTwoWickets() {

        PlayerMatchStats stats = new PlayerMatchStats(
                0,
                0,
                2,
                0,
                0,
                0,
                0,
                0,
                0,
                false
        );

        assertEquals(50, service.calculatePoints(stats));
    }


    @Test
    void shouldGiveThreeWicketBonus() {

        PlayerMatchStats stats = new PlayerMatchStats(
                0,
                0,
                3,
                0,
                0,
                0,
                0,
                0,
                0,
                false
        );

        // 75 base + 10 bonus
        assertEquals(85, service.calculatePoints(stats));
    }


    @Test
    void shouldGiveThreeAndFourWicketBonuses() {

        PlayerMatchStats stats = new PlayerMatchStats(
                0,
                0,
                4,
                0,
                0,
                0,
                0,
                0,
                0,
                false
        );

        // 100 + 10 + 15
        assertEquals(125, service.calculatePoints(stats));
    }


    @Test
    void shouldGiveBonusesUpToFiveWickets() {

        PlayerMatchStats stats = new PlayerMatchStats(
                0,
                0,
                5,
                0,
                0,
                0,
                0,
                0,
                0,
                false
        );

        // 125 + 10 + 15 + 25
        assertEquals(175, service.calculatePoints(stats));
    }


    // ---------------------------------------------------
    // STRIKE RATE
    // ---------------------------------------------------

    @Test
    void shouldNotApplyStrikeRateRuleBelowMinimumBalls() {

        PlayerMatchStats stats = new PlayerMatchStats(
                5,
                9,      // below 10-ball minimum
                0,
                0,
                0,
                0,
                0,
                0,
                0,
                false
        );

        assertEquals(5, service.calculatePoints(stats));
    }


    @Test
    void shouldApplyLowStrikeRatePenalty() {

        PlayerMatchStats stats = new PlayerMatchStats(
                9,
                10,     // SR = 90
                0,
                0,
                0,
                0,
                0,
                0,
                0,
                false
        );

        int expected = 9 + rules.lowStrikeRatePenalty();

        assertEquals(expected, service.calculatePoints(stats));
    }


    @Test
    void shouldNotAdjustPointsForNormalStrikeRate() {

        PlayerMatchStats stats = new PlayerMatchStats(
                12,
                10,     // SR = 120
                0,
                0,
                0,
                0,
                0,
                0,
                0,
                false
        );

        assertEquals(12, service.calculatePoints(stats));
    }


    @Test
    void shouldGiveHighStrikeRateBonus() {

        PlayerMatchStats stats = new PlayerMatchStats(
                15,
                10,     // SR = 150
                0,
                0,
                0,
                0,
                0,
                0,
                0,
                false
        );

        int expected = 15 + rules.highStrikeRateBonus();

        assertEquals(expected, service.calculatePoints(stats));
    }


    @Test
    void shouldGiveVeryHighStrikeRateBonus() {

        PlayerMatchStats stats = new PlayerMatchStats(
                20,
                10,     // SR = 200
                0,
                0,
                0,
                0,
                0,
                0,
                0,
                false
        );

        int expected = 20 + rules.veryHighStrikeRateBonus();

        assertEquals(expected, service.calculatePoints(stats));
    }


    // ---------------------------------------------------
    // ECONOMY RATE
    // ---------------------------------------------------

    @Test
    void shouldNotApplyEconomyRuleBelowOneOver() {

        PlayerMatchStats stats = new PlayerMatchStats(
                0,
                0,
                1,
                5,      // only 5 balls bowled
                3,
                0,
                0,
                0,
                0,
                false
        );

        // only base wicket points
        assertEquals(25, service.calculatePoints(stats));
    }


    @Test
    void shouldGiveExcellentEconomyBonus() {

        PlayerMatchStats stats = new PlayerMatchStats(
                0,
                0,
                1,
                12,     // 2 overs
                10,     // economy = 5
                0,
                0,
                0,
                0,
                false
        );

        int expected =
                25 + rules.excellentEconomyBonus();

        assertEquals(expected, service.calculatePoints(stats));
    }


    @Test
    void shouldGiveGoodEconomyBonus() {

        PlayerMatchStats stats = new PlayerMatchStats(
                0,
                0,
                1,
                12,
                14,     // economy = 7
                0,
                0,
                0,
                0,
                false
        );

        int expected =
                25 + rules.goodEconomyBonus();

        assertEquals(expected, service.calculatePoints(stats));
    }


    @Test
    void shouldNotAdjustPointsForNormalEconomy() {

        PlayerMatchStats stats = new PlayerMatchStats(
                0,
                0,
                1,
                12,
                18,     // economy = 9
                0,
                0,
                0,
                0,
                false
        );

        assertEquals(25, service.calculatePoints(stats));
    }


    @Test
    void shouldApplyPoorEconomyPenalty() {

        PlayerMatchStats stats = new PlayerMatchStats(
                0,
                0,
                1,
                12,
                22,     // economy = 11
                0,
                0,
                0,
                0,
                false
        );

        int expected =
                25 + rules.poorEconomyPenalty();

        assertEquals(expected, service.calculatePoints(stats));
    }


    // ---------------------------------------------------
    // FIELDING
    // ---------------------------------------------------

    @Test
    void shouldCalculateFieldingOnlyPoints() {

        PlayerMatchStats stats = new PlayerMatchStats(
                0,
                0,
                0,
                0,
                0,
                3,      // catches
                0,
                1,      // run-out
                1,      // stumping
                false
        );

        // catches = 3 × 8 = 24
        // run-out = 12
        // stumping = 12
        assertEquals(48, service.calculatePoints(stats));
    }


    // ---------------------------------------------------
    // COMBINED CASE
    // ---------------------------------------------------

    @Test
    void shouldCalculateCombinedBattingBowlingAndBonusPoints() {

        PlayerMatchStats stats = new PlayerMatchStats(
                100,
                50,     // SR = 200
                5,
                24,     // 4 overs
                20,     // economy = 5
                1,
                0,
                1,
                0,
                true
        );

        int expected =
                100
                        + 125
                        + 8
                        + 12
                        + 20
                        + 5
                        + 10
                        + 10
                        + 15
                        + 25
                        + rules.veryHighStrikeRateBonus()
                        + rules.excellentEconomyBonus();

        assertEquals(expected, service.calculatePoints(stats));
    }
}