package com.springmvcproject.todoApplication.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class DatabaseSeeder implements CommandLineRunner {
    private final JdbcTemplate jdbcTemplate;

    public DatabaseSeeder(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void run(String... args) throws Exception {
        try{
            // insert into localsurveiller
            jdbcTemplate.update(
                    "INSERT INTO localsurveillers (id, departement, commune, spi, nom, prenom, date_de_decision) VALUES (?,?,?,?,?,?,?)",
                    1L, "92", "026", "SPI", "muteb", "chris", "10-08-2025"
            );
            System.out.println("Inserted a local into db");
        }catch (Exception e){
            System.out.println("Failed to seed the database: " +  e);
        }
    }
}
