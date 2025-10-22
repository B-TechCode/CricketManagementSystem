package com.example.cricketqualifier.repository;

import com.example.cricketqualifier.entity.Player;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlayerRepository extends JpaRepository<Player, Long> {
    List<Player> findByTeamId(Long teamId);
    boolean existsByRegistrationNumber(String registrationNumber);
}
