package com.example.cricketqualifier.service;

import com.example.cricketqualifier.entity.Player;
import com.example.cricketqualifier.repository.PlayerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlayerService {

    @Autowired
    private PlayerRepository playerRepository;

    public List<Player> getAllPlayers() {
        return playerRepository.findAll();
    }

    public Optional<Player> getPlayerById(Long id) {
        return playerRepository.findById(id);
    }

    public Player savePlayer(Player player) {
        if (playerRepository.existsByRegistrationNumber(player.getRegistrationNumber())) {
            throw new RuntimeException("Registration number already exists");
        }
        return playerRepository.save(player);
    }

    public Player updatePlayer(Long id, Player playerDetails) {
        Optional<Player> optionalPlayer = playerRepository.findById(id);
        if (optionalPlayer.isPresent()) {
            Player player = optionalPlayer.get();
            player.setName(playerDetails.getName());
            player.setRegistrationNumber(playerDetails.getRegistrationNumber());
            player.setYear(playerDetails.getYear());
            player.setBranch(playerDetails.getBranch());
            player.setSection(playerDetails.getSection());
            player.setMobileNumber(playerDetails.getMobileNumber());
            return playerRepository.save(player);
        } else {
            throw new RuntimeException("Player not found");
        }
    }

    public void deletePlayer(Long id) {
        playerRepository.deleteById(id);
    }

    public List<Player> getPlayersByTeamId(Long teamId) {
        return playerRepository.findByTeamId(teamId);
    }
}
