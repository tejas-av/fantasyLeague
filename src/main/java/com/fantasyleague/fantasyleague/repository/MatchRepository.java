package com.fantasyleague.fantasyleague.repository;

import com.fantasyleague.fantasyleague.model.Match;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MatchRepository extends JpaRepository<Match,String> {
}
