package com.fantasyleague.fantasyleague.repository;

import com.fantasyleague.fantasyleague.model.PlayerMatchStats;
import com.fantasyleague.fantasyleague.model.PlayerMatchStatsId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlayerMatchStatsRepository extends JpaRepository<PlayerMatchStats,PlayerMatchStatsId> {
}
