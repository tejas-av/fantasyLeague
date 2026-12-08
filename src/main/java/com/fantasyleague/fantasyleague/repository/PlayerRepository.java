package com.fantasyleague.fantasyleague.repository;
import com.fantasyleague.fantasyleague.model.Player;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlayerRepository extends JpaRepository<Player,String>{
}
