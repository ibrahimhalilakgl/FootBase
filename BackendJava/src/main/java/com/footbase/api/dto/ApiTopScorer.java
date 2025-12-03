package com.footbase.api.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ApiTopScorer {
    private Player player;
    private Statistics[] statistics;

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public Statistics[] getStatistics() {
        return statistics;
    }

    public void setStatistics(Statistics[] statistics) {
        this.statistics = statistics;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Player {
        private int id;
        private String name;
        private String firstname;
        private String lastname;
        private int age;
        private String birth;
        private String nationality;
        private String height;
        private String weight;
        private boolean injured;
        private String photo;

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

        public String getFirstname() {
            return firstname;
        }

        public void setFirstname(String firstname) {
            this.firstname = firstname;
        }

        public String getLastname() {
            return lastname;
        }

        public void setLastname(String lastname) {
            this.lastname = lastname;
        }

        public int getAge() {
            return age;
        }

        public void setAge(int age) {
            this.age = age;
        }

        public String getBirth() {
            return birth;
        }

        public void setBirth(String birth) {
            this.birth = birth;
        }

        public String getNationality() {
            return nationality;
        }

        public void setNationality(String nationality) {
            this.nationality = nationality;
        }

        public String getHeight() {
            return height;
        }

        public void setHeight(String height) {
            this.height = height;
        }

        public String getWeight() {
            return weight;
        }

        public void setWeight(String weight) {
            this.weight = weight;
        }

        public boolean isInjured() {
            return injured;
        }

        public void setInjured(boolean injured) {
            this.injured = injured;
        }

        public String getPhoto() {
            return photo;
        }

        public void setPhoto(String photo) {
            this.photo = photo;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Statistics {
        private Team team;
        private League league;
        private Games games;
        private Substitutes substitutes;
        private Shots shots;
        private Goals goals;
        private Passes passes;
        private Tackles tackles;
        private Duels duels;
        private Dribbles dribbles;
        private Fouls fouls;
        private Cards cards;
        private Penalty penalty;

        public Team getTeam() {
            return team;
        }

        public void setTeam(Team team) {
            this.team = team;
        }

        public League getLeague() {
            return league;
        }

        public void setLeague(League league) {
            this.league = league;
        }

        public Games getGames() {
            return games;
        }

        public void setGames(Games games) {
            this.games = games;
        }

        public Substitutes getSubstitutes() {
            return substitutes;
        }

        public void setSubstitutes(Substitutes substitutes) {
            this.substitutes = substitutes;
        }

        public Shots getShots() {
            return shots;
        }

        public void setShots(Shots shots) {
            this.shots = shots;
        }

        public Goals getGoals() {
            return goals;
        }

        public void setGoals(Goals goals) {
            this.goals = goals;
        }

        public Passes getPasses() {
            return passes;
        }

        public void setPasses(Passes passes) {
            this.passes = passes;
        }

        public Tackles getTackles() {
            return tackles;
        }

        public void setTackles(Tackles tackles) {
            this.tackles = tackles;
        }

        public Duels getDuels() {
            return duels;
        }

        public void setDuels(Duels duels) {
            this.duels = duels;
        }

        public Dribbles getDribbles() {
            return dribbles;
        }

        public void setDribbles(Dribbles dribbles) {
            this.dribbles = dribbles;
        }

        public Fouls getFouls() {
            return fouls;
        }

        public void setFouls(Fouls fouls) {
            this.fouls = fouls;
        }

        public Cards getCards() {
            return cards;
        }

        public void setCards(Cards cards) {
            this.cards = cards;
        }

        public Penalty getPenalty() {
            return penalty;
        }

        public void setPenalty(Penalty penalty) {
            this.penalty = penalty;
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

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class League {
        private int id;
        private String name;
        private String country;
        private String logo;
        private String flag;
        private int season;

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

        public String getCountry() {
            return country;
        }

        public void setCountry(String country) {
            this.country = country;
        }

        public String getLogo() {
            return logo;
        }

        public void setLogo(String logo) {
            this.logo = logo;
        }

        public String getFlag() {
            return flag;
        }

        public void setFlag(String flag) {
            this.flag = flag;
        }

        public int getSeason() {
            return season;
        }

        public void setSeason(int season) {
            this.season = season;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Games {
        private int appearances;
        private int lineups;
        private int minutes;
        private String position;
        private String rating;
        private boolean captain;

        public int getAppearances() {
            return appearances;
        }

        public void setAppearances(int appearances) {
            this.appearances = appearances;
        }

        public int getLineups() {
            return lineups;
        }

        public void setLineups(int lineups) {
            this.lineups = lineups;
        }

        public int getMinutes() {
            return minutes;
        }

        public void setMinutes(int minutes) {
            this.minutes = minutes;
        }

        public String getPosition() {
            return position;
        }

        public void setPosition(String position) {
            this.position = position;
        }

        public String getRating() {
            return rating;
        }

        public void setRating(String rating) {
            this.rating = rating;
        }

        public boolean isCaptain() {
            return captain;
        }

        public void setCaptain(boolean captain) {
            this.captain = captain;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Substitutes {
        private int in;
        private int out;
        private int bench;

        public int getIn() {
            return in;
        }

        public void setIn(int in) {
            this.in = in;
        }

        public int getOut() {
            return out;
        }

        public void setOut(int out) {
            this.out = out;
        }

        public int getBench() {
            return bench;
        }

        public void setBench(int bench) {
            this.bench = bench;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Shots {
        private int total;
        private int on;

        public int getTotal() {
            return total;
        }

        public void setTotal(int total) {
            this.total = total;
        }

        public int getOn() {
            return on;
        }

        public void setOn(int on) {
            this.on = on;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Goals {
        private int total;
        private int conceded;
        private int assists;
        private int saves;

        public int getTotal() {
            return total;
        }

        public void setTotal(int total) {
            this.total = total;
        }

        public int getConceded() {
            return conceded;
        }

        public void setConceded(int conceded) {
            this.conceded = conceded;
        }

        public int getAssists() {
            return assists;
        }

        public void setAssists(int assists) {
            this.assists = assists;
        }

        public int getSaves() {
            return saves;
        }

        public void setSaves(int saves) {
            this.saves = saves;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Passes {
        private int total;
        private int key;
        private int accuracy;

        public int getTotal() {
            return total;
        }

        public void setTotal(int total) {
            this.total = total;
        }

        public int getKey() {
            return key;
        }

        public void setKey(int key) {
            this.key = key;
        }

        public int getAccuracy() {
            return accuracy;
        }

        public void setAccuracy(int accuracy) {
            this.accuracy = accuracy;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Tackles {
        private int total;
        private int blocks;
        private int interceptions;

        public int getTotal() {
            return total;
        }

        public void setTotal(int total) {
            this.total = total;
        }

        public int getBlocks() {
            return blocks;
        }

        public void setBlocks(int blocks) {
            this.blocks = blocks;
        }

        public int getInterceptions() {
            return interceptions;
        }

        public void setInterceptions(int interceptions) {
            this.interceptions = interceptions;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Duels {
        private int total;
        private int won;

        public int getTotal() {
            return total;
        }

        public void setTotal(int total) {
            this.total = total;
        }

        public int getWon() {
            return won;
        }

        public void setWon(int won) {
            this.won = won;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Dribbles {
        private int attempts;
        private int success;
        private int past;

        public int getAttempts() {
            return attempts;
        }

        public void setAttempts(int attempts) {
            this.attempts = attempts;
        }

        public int getSuccess() {
            return success;
        }

        public void setSuccess(int success) {
            this.success = success;
        }

        public int getPast() {
            return past;
        }

        public void setPast(int past) {
            this.past = past;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Fouls {
        private int drawn;
        private int committed;

        public int getDrawn() {
            return drawn;
        }

        public void setDrawn(int drawn) {
            this.drawn = drawn;
        }

        public int getCommitted() {
            return committed;
        }

        public void setCommitted(int committed) {
            this.committed = committed;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Cards {
        private int yellow;
        private int yellowred;
        private int red;

        public int getYellow() {
            return yellow;
        }

        public void setYellow(int yellow) {
            this.yellow = yellow;
        }

        public int getYellowred() {
            return yellowred;
        }

        public void setYellowred(int yellowred) {
            this.yellowred = yellowred;
        }

        public int getRed() {
            return red;
        }

        public void setRed(int red) {
            this.red = red;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Penalty {
        private int won;
        private int commited;
        private int scored;
        private int missed;
        private int saved;

        public int getWon() {
            return won;
        }

        public void setWon(int won) {
            this.won = won;
        }

        public int getCommited() {
            return commited;
        }

        public void setCommited(int commited) {
            this.commited = commited;
        }

        public int getScored() {
            return scored;
        }

        public void setScored(int scored) {
            this.scored = scored;
        }

        public int getMissed() {
            return missed;
        }

        public void setMissed(int missed) {
            this.missed = missed;
        }

        public int getSaved() {
            return saved;
        }

        public void setSaved(int saved) {
            this.saved = saved;
        }
    }
}

