package com.example.prem_stats.repo;

import com.example.prem_stats.model.Player;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PlayerRepo extends JpaRepository<Player, Integer> {
    void deleteByName(String name);
    Optional<Player> findByName(String name);
}
