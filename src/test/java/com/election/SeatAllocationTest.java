package com.election;

import com.election.model.District;
import com.election.model.Party;
import com.election.service.SeatAllocationService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SeatAllocationTest {
    
    @Test
    public void testBasicSeatAllocation() {
        // Create a district with 10 seats
        District district = new District("Test District", 10);
        district.setTotalValidVotes(1000);
        
        // Add parties
        district.addParty(new Party("Party A", 400));
        district.addParty(new Party("Party B", 300));
        district.addParty(new Party("Party C", 200));
        district.addParty(new Party("Party D", 50));  // Below 5% threshold
        district.addParty(new Party("Party E", 50));  // Below 5% threshold
        
        // Process allocation
        SeatAllocationService service = new SeatAllocationService();
        service.processDistrict(district);
        
        // Verify results
        assertEquals(50.0, district.getFivePercentThreshold()); // 5% of 1000
        assertEquals(900, district.getQualifiedVoteCount()); // 400 + 300 + 200
        assertEquals(100, district.getDisqualifiedVoteCount()); // 50 + 50
        assertEquals("Party A", district.getBonusSeatParty()); // Highest voted party
        
        // Check seat allocation
        Party partyA = district.getParties().stream()
                .filter(p -> p.getName().equals("Party A"))
                .findFirst().orElse(null);
        Party partyB = district.getParties().stream()
                .filter(p -> p.getName().equals("Party B"))
                .findFirst().orElse(null);
        Party partyC = district.getParties().stream()
                .filter(p -> p.getName().equals("Party C"))
                .findFirst().orElse(null);
        
        assertNotNull(partyA);
        assertNotNull(partyB);
        assertNotNull(partyC);
        
        // Party A should get bonus seat + proportional seats
        assertTrue(partyA.getSeats() > 0);
        assertTrue(partyB.getSeats() > 0);
        assertTrue(partyC.getSeats() > 0);
        
        // Total seats should equal 10
        int totalSeats = district.getParties().stream()
                .mapToInt(Party::getSeats)
                .sum();
        assertEquals(10, totalSeats);
    }
    
    @Test
    public void testAllPartiesBelowThreshold() {
        District district = new District("Test District", 5);
        district.setTotalValidVotes(1000);
        
        // Add parties all below 5% threshold
        district.addParty(new Party("Party A", 30));
        district.addParty(new Party("Party B", 20));
        district.addParty(new Party("Party C", 10));
        
        SeatAllocationService service = new SeatAllocationService();
        service.processDistrict(district);
        
        // All parties should be disqualified
        assertEquals(0, district.getQualifiedParties().size());
        assertEquals(3, district.getDisqualifiedParties().size());
        assertEquals(0, district.getQualifiedVoteCount());
        assertEquals(60, district.getDisqualifiedVoteCount());
    }
    
    @Test
    public void testExactVoteDistribution() {
        District district = new District("Test District", 4);
        district.setTotalValidVotes(1000);
        
        // Add parties with exact distribution
        district.addParty(new Party("Party A", 500)); // 50%
        district.addParty(new Party("Party B", 300)); // 30%
        district.addParty(new Party("Party C", 200)); // 20%
        
        SeatAllocationService service = new SeatAllocationService();
        service.processDistrict(district);
        
        // All parties should be qualified
        assertEquals(3, district.getQualifiedParties().size());
        assertEquals(0, district.getDisqualifiedParties().size());
        assertEquals(1000, district.getQualifiedVoteCount());
        
        // Party A should get bonus seat
        assertEquals("Party A", district.getBonusSeatParty());
    }
} 