package com.footbase.api.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ApiLeague {
    private League league;
    private Country country;
    private Season[] seasons;

    public League getLeague() {
        return league;
    }

    public void setLeague(League league) {
        this.league = league;
    }

    public Country getCountry() {
        return country;
    }

    public void setCountry(Country country) {
        this.country = country;
    }

    public Season[] getSeasons() {
        return seasons;
    }

    public void setSeasons(Season[] seasons) {
        this.seasons = seasons;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class League {
        private int id;
        private String name;
        private String type;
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

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getLogo() {
            return logo;
        }

        public void setLogo(String logo) {
            this.logo = logo;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Country {
        private String name;
        private String code;
        private String flag;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public String getFlag() {
            return flag;
        }

        public void setFlag(String flag) {
            this.flag = flag;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Season {
        private int year;
        private String start;
        private String end;
        private boolean current;
        private Coverage coverage;

        public int getYear() {
            return year;
        }

        public void setYear(int year) {
            this.year = year;
        }

        public String getStart() {
            return start;
        }

        public void setStart(String start) {
            this.start = start;
        }

        public String getEnd() {
            return end;
        }

        public void setEnd(String end) {
            this.end = end;
        }

        public boolean isCurrent() {
            return current;
        }

        public void setCurrent(boolean current) {
            this.current = current;
        }

        public Coverage getCoverage() {
            return coverage;
        }

        public void setCoverage(Coverage coverage) {
            this.coverage = coverage;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Coverage {
        private boolean fixtures;
        private boolean standings;
        private boolean players;
        private boolean topScorers;
        private boolean topAssists;
        private boolean topCards;
        private boolean injuries;
        private boolean predictions;
        private boolean odds;

        public boolean isFixtures() {
            return fixtures;
        }

        public void setFixtures(boolean fixtures) {
            this.fixtures = fixtures;
        }

        public boolean isStandings() {
            return standings;
        }

        public void setStandings(boolean standings) {
            this.standings = standings;
        }

        public boolean isPlayers() {
            return players;
        }

        public void setPlayers(boolean players) {
            this.players = players;
        }

        public boolean isTopScorers() {
            return topScorers;
        }

        public void setTopScorers(boolean topScorers) {
            this.topScorers = topScorers;
        }

        public boolean isTopAssists() {
            return topAssists;
        }

        public void setTopAssists(boolean topAssists) {
            this.topAssists = topAssists;
        }

        public boolean isTopCards() {
            return topCards;
        }

        public void setTopCards(boolean topCards) {
            this.topCards = topCards;
        }

        public boolean isInjuries() {
            return injuries;
        }

        public void setInjuries(boolean injuries) {
            this.injuries = injuries;
        }

        public boolean isPredictions() {
            return predictions;
        }

        public void setPredictions(boolean predictions) {
            this.predictions = predictions;
        }

        public boolean isOdds() {
            return odds;
        }

        public void setOdds(boolean odds) {
            this.odds = odds;
        }
    }
}

