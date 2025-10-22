package com.example.cricketqualifier.service;

import com.example.cricketqualifier.entity.Team;
import com.example.cricketqualifier.repository.TeamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TeamService {

    @Autowired
    private TeamRepository teamRepository;

    public List<Team> getAllTeams() {
        return teamRepository.findAll();
    }

    public Optional<Team> getTeamById(Long id) {
        return teamRepository.findById(id);
    }

    public Team saveTeam(Team team) {
        if (teamRepository.existsByTeamName(team.getTeamName())) {
            throw new RuntimeException("Team name already exists");
        }
        return teamRepository.save(team);
    }

    public Team updateTeam(Long id, Team teamDetails) {
        Optional<Team> optionalTeam = teamRepository.findById(id);
        if (optionalTeam.isPresent()) {
            Team team = optionalTeam.get();
            team.setTeamName(teamDetails.getTeamName());
            team.setInstituteName(teamDetails.getInstituteName());
            team.setCaptain(teamDetails.getCaptain());
            team.setViceCaptain(teamDetails.getViceCaptain());
            return teamRepository.save(team);
        } else {
            throw new RuntimeException("Team not found");
        }
    }

    public void deleteTeam(Long id) {
        teamRepository.deleteById(id);
    }

    public List<Team> getTeamsByInstitute(String instituteName) {
        return teamRepository.findByInstituteName(instituteName);
    }
}
