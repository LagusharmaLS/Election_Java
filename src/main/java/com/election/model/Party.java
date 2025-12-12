package com.election.model;

public class Party {
    private String name;
    private int voteCount;
    private int seats;
    private double remainder;
    private boolean qualified;
    private boolean disqualified;
    
    public Party(String name, int voteCount) {
        this.name = name;
        this.voteCount = voteCount;
        this.seats = 0;
        this.remainder = 0.0;
        this.qualified = false;
        this.disqualified = false;
    }
    
    // Getters
    public String getName() {
        return name;
    }
    
    public int getVoteCount() {
        return voteCount;
    }
    
    public int getSeats() {
        return seats;
    }
    
    public double getRemainder() {
        return remainder;
    }
    
    public boolean isQualified() {
        return qualified;
    }
    
    public boolean isDisqualified() {
        return disqualified;
    }
    
    // Setters
    public void setName(String name) {
        this.name = name;
    }
    
    public void setVoteCount(int voteCount) {
        this.voteCount = voteCount;
    }
    
    public void setSeats(int seats) {
        this.seats = seats;
    }
    
    public void setRemainder(double remainder) {
        this.remainder = remainder;
    }
    
    public void setQualified(boolean qualified) {
        this.qualified = qualified;
    }
    
    public void setDisqualified(boolean disqualified) {
        this.disqualified = disqualified;
    }
} 