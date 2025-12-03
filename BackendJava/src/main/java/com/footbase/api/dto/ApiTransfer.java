package com.footbase.api.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ApiTransfer {
    private Player player;
    private Transfer[] transfers;

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public Transfer[] getTransfers() {
        return transfers;
    }

    public void setTransfers(Transfer[] transfers) {
        this.transfers = transfers;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Player {
        private int id;
        private String name;

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Transfer {
        private TeamDate date;
        private TeamDate type;
        private TeamDate teams;

        public TeamDate getDate() {
            return date;
        }

        public void setDate(TeamDate date) {
            this.date = date;
        }

        public TeamDate getType() {
            return type;
        }

        public void setType(TeamDate type) {
            this.type = type;
        }

        public TeamDate getTeams() {
            return teams;
        }

        public void setTeams(TeamDate teams) {
            this.teams = teams;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class TeamDate {
        private Team in;
        private Team out;
        private String date;

        public Team getIn() {
            return in;
        }

        public void setIn(Team in) {
            this.in = in;
        }

        public Team getOut() {
            return out;
        }

        public void setOut(Team out) {
            this.out = out;
        }

        public String getDate() {
            return date;
        }

        public void setDate(String date) {
            this.date = date;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Team {
        private int id;
        private String name;
        private String logo;

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getLogo() {
            return logo;
        }

        public void setLogo(String logo) {
            this.logo = logo;
        }
    }
}

