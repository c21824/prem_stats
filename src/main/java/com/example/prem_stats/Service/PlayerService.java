package com.example.prem_stats.Service;

import com.example.prem_stats.model.Player;
import com.example.prem_stats.repo.PlayerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PlayerService {
    @Autowired
    private PlayerRepo playerRepo;

    public List<Player> getAllPlayers(){
        return playerRepo.findAll();
    }

    public List<Player> getPlayersByTeam(String team){
        return playerRepo.findAll().stream().
                filter(p->p.getTeam().equals(team)).
                collect(Collectors.toList());
    }

    public List<Player> getPlayersByName(String searchText) {
        return playerRepo.findAll().stream()
                .filter(player -> player.getName().toLowerCase().contains(searchText.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Player> getPlayersByPosition(String searchText) {
        return playerRepo.findAll().stream()
                .filter(player -> player.getPos().toLowerCase().contains(searchText.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Player> getPlayersByNation(String searchText) {
        return playerRepo.findAll().stream()
                .filter(player -> player.getNation().toLowerCase().contains(searchText.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Player> getPlayersByTeamAndPosition(String team, String position){
        return playerRepo.findAll().stream().
                filter(p->p.getTeam().equals(team) && p.getPos().equals(position)).
                collect(Collectors.toList());
    }

    public Player addPlayer(Player player){
        return playerRepo.save(player);
    }

    public Player updatePlayer(Player player){
        Optional<Player> exstingPlayer = playerRepo.findByName(player.getName());
        if(exstingPlayer.isPresent()){
            Player playerToUpdate = exstingPlayer.get();
            playerToUpdate.setName(player.getName());
            playerToUpdate.setTeam(player.getTeam());
            playerToUpdate.setPos(player.getPos());
            playerToUpdate.setNation(player.getNation());
            playerRepo.save(playerToUpdate);
            return playerToUpdate;
        }
        return null;
    }

    public void deletePlayer(String name){
        playerRepo.deleteByName(name);
    }
}
