package com.example.cricketqualifier.controller;

import com.example.cricketqualifier.entity.Team;
import com.example.cricketqualifier.service.TeamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Controller
@RequestMapping("/matches")
public class MatchController {

    @Autowired
    private TeamService teamService;

    @GetMapping("/draw-sheet")
    public String generateDrawSheet(Model model) {
        List<Team> allTeams = teamService.getAllTeams();
        Collections.shuffle(allTeams); // Randomize the order

        List<List<Team>> pools = new ArrayList<>();
        int poolSize = 8;
        for (int i = 0; i < allTeams.size(); i += poolSize) {
            int end = Math.min(i + poolSize, allTeams.size());
            pools.add(allTeams.subList(i, end));
        }

        model.addAttribute("pools", pools);
        return "draw-sheet";
    }

    @GetMapping("/promotion-results")
    public String showPromotionResults(Model model) {
        // Assuming top teams from each pool qualify, for simplicity, take top 2 from each pool
        List<Team> allTeams = teamService.getAllTeams();
        Collections.shuffle(allTeams);

        List<List<Team>> pools = new ArrayList<>();
        int poolSize = 8;
        for (int i = 0; i < allTeams.size(); i += poolSize) {
            int end = Math.min(i + poolSize, allTeams.size());
            pools.add(allTeams.subList(i, end));
        }

        List<Team> promotedTeams = new ArrayList<>();
        for (List<Team> pool : pools) {
            if (pool.size() >= 2) {
                promotedTeams.add(pool.get(0)); // Top team
                promotedTeams.add(pool.get(1)); // Second top
            } else if (pool.size() == 1) {
                promotedTeams.add(pool.get(0));
            }
        }

        model.addAttribute("promotedTeams", promotedTeams);
        return "promotion-results";
    }
}
