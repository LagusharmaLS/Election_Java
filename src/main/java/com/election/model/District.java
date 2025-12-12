package com.election.model;

import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class District {
    private String name;
    private int totalSeats;
    private List<Party> parties;
    private int totalValidVotes;
    private int qualifiedVoteCount;
    private int disqualifiedVoteCount;
    private double votesPerSeat;
    private int remainingSeats;
    private String bonusSeatParty;
    
    public District(String name, int totalSeats) {
        this.name = name;
        this.totalSeats = totalSeats;
        this.parties = new ArrayList<>();
        this.totalValidVotes = 0;
        this.qualifiedVoteCount = 0;
        this.disqualifiedVoteCount = 0;
        this.votesPerSeat = 0.0;
        this.remainingSeats = totalSeats;
        this.bonusSeatParty = null;
    }
    
    // Getters
    public String getName() {
        return name;
    }
    
    public int getTotalSeats() {
        return totalSeats;
    }
    
    public List<Party> getParties() {
        return parties;
    }
    
    public int getTotalValidVotes() {
        return totalValidVotes;
    }
    
    public int getQualifiedVoteCount() {
        return qualifiedVoteCount;
    }
    
    public int getDisqualifiedVoteCount() {
        return disqualifiedVoteCount;
    }
    
    public double getVotesPerSeat() {
        return votesPerSeat;
    }
    
    public int getRemainingSeats() {
        return remainingSeats;
    }
    
    public String getBonusSeatParty() {
        return bonusSeatParty;
    }
    
    public double getFivePercentThreshold() {
        return totalValidVotes * 0.05;
    }
    
    public List<Party> getQualifiedParties() {
        return parties.stream()
                .filter(Party::isQualified)
                .sorted((p1, p2) -> Integer.compare(p2.getVoteCount(), p1.getVoteCount()))
                .collect(Collectors.toList());
    }
    
    public List<Party> getDisqualifiedParties() {
        return parties.stream()
                .filter(Party::isDisqualified)
                .collect(Collectors.toList());
    }
    
    public Party getHighestVotedParty() {
        return parties.stream()
                .filter(Party::isQualified)
                .max((p1, p2) -> Integer.compare(p1.getVoteCount(), p2.getVoteCount()))
                .orElse(null);
    }
    
    // Setters
    public void setName(String name) {
        this.name = name;
    }
    
    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
    }
    
    public void setParties(List<Party> parties) {
        this.parties = parties;
    }
    
    public void setTotalValidVotes(int totalValidVotes) {
        this.totalValidVotes = totalValidVotes;
    }
    
    public void setQualifiedVoteCount(int qualifiedVoteCount) {
        this.qualifiedVoteCount = qualifiedVoteCount;
    }
    
    public void setDisqualifiedVoteCount(int disqualifiedVoteCount) {
        this.disqualifiedVoteCount = disqualifiedVoteCount;
    }
    
    public void setVotesPerSeat(double votesPerSeat) {
        this.votesPerSeat = votesPerSeat;
    }
    
    public void setRemainingSeats(int remainingSeats) {
        this.remainingSeats = remainingSeats;
    }
    
    public void setBonusSeatParty(String bonusSeatParty) {
        this.bonusSeatParty = bonusSeatParty;
    }
    
    // Methods
    public void addParty(Party party) {
        parties.add(party);
        totalValidVotes += party.getVoteCount();
    }
    
    public void calculateQualifiedVoteCount() {
        this.qualifiedVoteCount = getQualifiedParties().stream()
                .mapToInt(Party::getVoteCount)
                .sum();
    }
    
    public void calculateDisqualifiedVoteCount() {
        this.disqualifiedVoteCount = getDisqualifiedParties().stream()
                .mapToInt(Party::getVoteCount)
                .sum();
    }
    
    public void calculateVotesPerSeat() {
        if (qualifiedVoteCount > 0 && remainingSeats > 0) {
            this.votesPerSeat = (double) qualifiedVoteCount / remainingSeats;
        } else {
            this.votesPerSeat = 0.0;
        }
    }
} 