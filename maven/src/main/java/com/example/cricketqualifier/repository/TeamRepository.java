package com.example.cricketqualifier.repository;

import com.example.cricketqualifier.entity.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TeamRepository extends JpaRepository<Team, Long> {
    List<Team> findByInstituteName(String instituteName);
    boolean existsByTeamName(String teamName);
}
