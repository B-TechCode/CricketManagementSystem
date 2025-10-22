package com.example.cricketqualifier.controller;

import com.example.cricketqualifier.entity.Team;
import com.example.cricketqualifier.service.TeamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/teams")
public class TeamController {

    @Autowired
    private TeamService teamService;

    @GetMapping
    public String getAllTeams(Model model) {
        List<Team> teams = teamService.getAllTeams();
        model.addAttribute("teams", teams);
        return "teams";
    }

    @GetMapping("/{id}")
    public String getTeamById(@PathVariable Long id, Model model) {
        Team team = teamService.getTeamById(id).orElse(null);
        if (team == null) {
            return "redirect:/teams";
        }
        model.addAttribute("team", team);
        return "team-detail";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("team", new Team());
        return "team-form";
    }

    @PostMapping
    public String createTeam(@ModelAttribute Team team) {
        teamService.saveTeam(team);
        return "redirect:/teams";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Team team = teamService.getTeamById(id).orElse(null);
        model.addAttribute("team", team);
        return "team-form";
    }

    @PostMapping("/{id}")
    public String updateTeam(@PathVariable Long id, @ModelAttribute Team team) {
        teamService.updateTeam(id, team);
        return "redirect:/teams";
    }

    @GetMapping("/{id}/delete")
    public String deleteTeam(@PathVariable Long id) {
        teamService.deleteTeam(id);
        return "redirect:/teams";
    }

    @GetMapping("/institute/{instituteName}")
    public String getTeamsByInstitute(@PathVariable String instituteName, Model model) {
        List<Team> teams = teamService.getTeamsByInstitute(instituteName);
        model.addAttribute("teams", teams);
        model.addAttribute("instituteName", instituteName);
        return "teams-by-institute";
    }
}
