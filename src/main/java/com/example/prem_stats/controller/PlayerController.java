package com.example.prem_stats.controller;

import com.example.prem_stats.Service.PlayerService;
import com.example.prem_stats.model.Player;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping(path="api/v1/player")
public class PlayerController {
    @Autowired
    private PlayerService playerService;

    @GetMapping
    public List<Player> getPlayers(
            @RequestParam(required = false) String team,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String position,
            @RequestParam(required = false) String nation){
        if (team != null && position != null) {
            return playerService.getPlayersByTeamAndPosition(team, position);
        }
        else if (team != null){
            System.out.println("Team: " + team);
            List<Player> players = playerService.getPlayersByTeam(team);
            if(players.isEmpty()){
                System.out.println("null");
            }
            else{
                for (Player player : players){
                    System.out.println(player.getName());
                }
            }
            return playerService.getPlayersByTeam(team);
        }
        else if(name != null){
            return playerService.getPlayersByName(name);
        }
        else if(position != null){
            return playerService.getPlayersByPosition(position);
        }
        else if(nation != null){
            System.out.println("Nation: " + nation);
            return playerService.getPlayersByNation(nation);
        }
        else{
            return playerService.getAllPlayers();
        }

    }

    @PostMapping
    public ResponseEntity<Player> addPlayer(@RequestBody Player player){
        try{
            Player createdPlayer = playerService.addPlayer(player);
            return new ResponseEntity<>(createdPlayer, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping
    public ResponseEntity<Player> updatePlayer(@RequestBody Player player){
        try{
            Player updatedPlayer = playerService.updatePlayer(player);
            return new ResponseEntity<>(updatedPlayer, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{playerName}")
    public ResponseEntity<String> deletePlayer(@PathVariable("playerName") String playerName){
        try{
            playerService.deletePlayer(playerName);
            return new ResponseEntity<>("Player deleted successfully", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Player cound't be deleted",HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
