package com.example.cricketqualifier.controller;

import com.example.cricketqualifier.entity.Player;
import com.example.cricketqualifier.entity.Team;
import com.example.cricketqualifier.service.PlayerService;
import com.example.cricketqualifier.service.TeamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/players")
public class PlayerController {

    @Autowired
    private PlayerService playerService;

    @Autowired
    private TeamService teamService;

    @GetMapping
    public String getAllPlayers(Model model) {
        List<Player> players = playerService.getAllPlayers();
        model.addAttribute("players", players);
        return "players";
    }

    @GetMapping("/{id}")
    public String getPlayerById(@PathVariable Long id, Model model) {
        Player player = playerService.getPlayerById(id).orElse(null);
        if (player == null) {
            return "redirect:/players";
        }
        model.addAttribute("player", player);
        return "player-detail";
    }

    @GetMapping("/new")
    public String showCreateForm(@RequestParam(required = false) Long teamId, Model model) {
        model.addAttribute("player", new Player());
        List<Team> teams = teamService.getAllTeams();
        model.addAttribute("teams", teams);
        if (teamId != null) {
            Team team = teamService.getTeamById(teamId).orElse(null);
            model.addAttribute("selectedTeam", team);
        }
        return "player-form";
    }

    @PostMapping
    public String createPlayer(@ModelAttribute Player player) {
        playerService.savePlayer(player);
        return "redirect:/players";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Player player = playerService.getPlayerById(id).orElse(null);
        List<Team> teams = teamService.getAllTeams();
        model.addAttribute("player", player);
        model.addAttribute("teams", teams);
        return "player-form";
    }

    @PostMapping("/{id}")
    public String updatePlayer(@PathVariable Long id, @ModelAttribute Player player) {
        playerService.updatePlayer(id, player);
        return "redirect:/players";
    }

    @GetMapping("/{id}/delete")
    public String deletePlayer(@PathVariable Long id) {
        playerService.deletePlayer(id);
        return "redirect:/players";
    }

    @GetMapping("/team/{teamId}")
    public String getPlayersByTeam(@PathVariable Long teamId, Model model) {
        List<Player> players = playerService.getPlayersByTeamId(teamId);
        Team team = teamService.getTeamById(teamId).orElse(null);
        model.addAttribute("players", players);
        model.addAttribute("team", team);
        return "players-by-team";
    }
}
