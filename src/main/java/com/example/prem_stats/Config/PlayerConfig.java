package com.example.prem_stats.Config;

import com.example.prem_stats.model.Player;
import com.example.prem_stats.repo.PlayerRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PlayerConfig {
    @Bean
    CommandLineRunner commandLineRunner(PlayerRepo playerRepo) {
        return args -> {
            Player gabriel = new Player(
                    "Gabriel"
            );

            Player alex = new Player(
                    "Alex"
            );
        };
    }
}
