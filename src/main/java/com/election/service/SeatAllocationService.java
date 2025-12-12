package com.election.service;

import com.election.model.District;
import com.election.model.Party;
import java.util.List;
import java.util.stream.Collectors;

public class SeatAllocationService {
    
    public void processDistrict(District district) {
        // Step 1: Calculate 5% threshold and disqualify parties
        calculateFivePercentThreshold(district);
        
        // Step 2: Calculate qualified and disqualified vote counts
        district.calculateQualifiedVoteCount();
        district.calculateDisqualifiedVoteCount();
        
        // Step 3: Give bonus seat to highest voted party
        allocateBonusSeat(district);
        
        // Step 4: Calculate votes per seat
        district.calculateVotesPerSeat();
        
        // Step 5: Allocate seats based on vote counts
        allocateSeats(district);
        
        // Step 6: Allocate remaining seats based on remainders
        allocateRemainingSeats(district);
    }
    
    private void calculateFivePercentThreshold(District district) {
        double threshold = district.getFivePercentThreshold();
        
        for (Party party : district.getParties()) {
            if (party.getVoteCount() < threshold) {
                party.setDisqualified(true);
            } else {
                party.setQualified(true);
            }
        }
    }
    
    private void allocateBonusSeat(District district) {
        Party highestVotedParty = district.getHighestVotedParty();
        if (highestVotedParty != null && highestVotedParty.isQualified()) {
            highestVotedParty.setSeats(highestVotedParty.getSeats() + 1);
            district.setBonusSeatParty(highestVotedParty.getName());
            district.setRemainingSeats(district.getRemainingSeats() - 1);
        }
    }
    
    private void allocateSeats(District district) {
        double votesPerSeat = district.getVotesPerSeat();
        if (votesPerSeat <= 0) return;
        
        List<Party> qualifiedParties = district.getQualifiedParties();
        
        for (Party party : qualifiedParties) {
            if (party.getName().equals(district.getBonusSeatParty())) {
                continue; // Skip bonus seat party as it already got one seat
            }
            
            double seats = party.getVoteCount() / votesPerSeat;
            int allocatedSeats = (int) Math.floor(seats);
            double remainder = party.getVoteCount() % votesPerSeat;
            
            party.setSeats(party.getSeats() + allocatedSeats);
            party.setRemainder(remainder);
            
            district.setRemainingSeats(district.getRemainingSeats() - allocatedSeats);
        }
    }
    
    private void allocateRemainingSeats(District district) {
        List<Party> qualifiedParties = district.getQualifiedParties();
        int remainingSeats = district.getRemainingSeats();
        
        while (remainingSeats > 0) {
            // Find party with highest remainder
            Party highestRemainderParty = qualifiedParties.stream()
                    .max((p1, p2) -> Double.compare(p1.getRemainder(), p2.getRemainder()))
                    .orElse(null);
            
            if (highestRemainderParty != null) {
                highestRemainderParty.setSeats(highestRemainderParty.getSeats() + 1);
                highestRemainderParty.setRemainder(0.0); // Reset remainder after allocation
                remainingSeats--;
                district.setRemainingSeats(remainingSeats);
            } else {
                break;
            }
        }
    }
    
    public String generateReport(District district) {
        StringBuilder report = new StringBuilder();
        report.append("=== ELECTION SEAT ALLOCATION REPORT ===\n");
        report.append("District: ").append(district.getName()).append("\n");
        report.append("Total Seats: ").append(district.getTotalSeats()).append("\n");
        report.append("Total Valid Votes: ").append(district.getTotalValidVotes()).append("\n");
        report.append("Number of Parties: ").append(district.getParties().size()).append("\n\n");
        
        // 5% threshold information
        report.append("5% Threshold: ").append(String.format("%.0f", district.getFivePercentThreshold())).append(" votes\n\n");
        
        // Qualified parties
        report.append("QUALIFIED PARTIES (in descending order):\n");
        List<Party> qualifiedParties = district.getQualifiedParties();
        for (int i = 0; i < qualifiedParties.size(); i++) {
            Party party = qualifiedParties.get(i);
            report.append(String.format("%d. %s - %d votes\n", i + 1, party.getName(), party.getVoteCount()));
        }
        report.append("Qualified Vote Count: ").append(district.getQualifiedVoteCount()).append("\n\n");
        
        // Disqualified parties
        List<Party> disqualifiedParties = district.getDisqualifiedParties();
        if (!disqualifiedParties.isEmpty()) {
            report.append("DISQUALIFIED PARTIES:\n");
            for (Party party : disqualifiedParties) {
                report.append(String.format("- %s - %d votes\n", party.getName(), party.getVoteCount()));
            }
            report.append("Disqualified Vote Count: ").append(district.getDisqualifiedVoteCount()).append("\n\n");
        }
        
        // Bonus seat
        report.append("BONUS SEAT: ").append(district.getBonusSeatParty()).append("\n\n");
        
        // Votes per seat
        report.append("Votes per Seat: ").append(String.format("%.2f", district.getVotesPerSeat())).append("\n\n");
        
        // Final seat allocation
        report.append("FINAL SEAT ALLOCATION:\n");
        for (Party party : qualifiedParties) {
            report.append(String.format("- %s: %d seats\n", party.getName(), party.getSeats()));
        }
        report.append("\nRemaining Seats: ").append(district.getRemainingSeats()).append("\n");
        
        return report.toString();
    }
} 