package com.fantasyleague.fantasyleague.scoring;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration

public class ScoringConfig {

    @Bean
    public ScoringRules scoringRules() {
        return DefaultScoringRules.IPL_V1;
    }

}
