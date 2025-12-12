package com.election.controller;

import com.election.model.District;
import com.election.model.Party;
import com.election.service.SeatAllocationService;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;

public class ElectionRestController {
    
    private final SeatAllocationService allocationService = new SeatAllocationService();
    
    public Map<String, Object> processDistrict(Map<String, Object> request) {
        try {
            // Extract district information from request
            String districtName = (String) request.get("name");
            Integer totalSeats = (Integer) request.get("totalSeats");
            List<Map<String, Object>> partiesData = (List<Map<String, Object>>) request.get("parties");
            
            // Create district
            District district = new District(districtName, totalSeats);
            
            // Add parties
            for (Map<String, Object> partyData : partiesData) {
                String partyName = (String) partyData.get("name");
                Integer voteCount = (Integer) partyData.get("voteCount");
                Party party = new Party(partyName, voteCount);
                district.addParty(party);
            }
            
            // Process the district
            allocationService.processDistrict(district);
            
            // Prepare response
            Map<String, Object> response = new HashMap<>();
            response.put("districtName", district.getName());
            response.put("totalSeats", district.getTotalSeats());
            response.put("totalValidVotes", district.getTotalValidVotes());
            response.put("fivePercentThreshold", district.getFivePercentThreshold());
            
            // Qualified parties
            List<Map<String, Object>> qualifiedParties = new ArrayList<>();
            for (Party party : district.getQualifiedParties()) {
                Map<String, Object> partyMap = new HashMap<>();
                partyMap.put("name", party.getName());
                partyMap.put("voteCount", party.getVoteCount());
                partyMap.put("seats", party.getSeats());
                partyMap.put("remainder", party.getRemainder());
                partyMap.put("qualified", party.isQualified());
                partyMap.put("disqualified", party.isDisqualified());
                qualifiedParties.add(partyMap);
            }
            response.put("qualifiedParties", qualifiedParties);
            
            // Disqualified parties
            List<Map<String, Object>> disqualifiedParties = new ArrayList<>();
            for (Party party : district.getDisqualifiedParties()) {
                Map<String, Object> partyMap = new HashMap<>();
                partyMap.put("name", party.getName());
                partyMap.put("voteCount", party.getVoteCount());
                partyMap.put("seats", party.getSeats());
                partyMap.put("remainder", party.getRemainder());
                partyMap.put("qualified", party.isQualified());
                partyMap.put("disqualified", party.isDisqualified());
                disqualifiedParties.add(partyMap);
            }
            response.put("disqualifiedParties", disqualifiedParties);
            
            response.put("bonusSeatParty", district.getBonusSeatParty());
            response.put("votesPerSeat", district.getVotesPerSeat());
            response.put("remainingSeats", district.getRemainingSeats());
            
            // Final allocation summary
            List<Map<String, Object>> finalAllocation = new ArrayList<>();
            for (Party party : district.getQualifiedParties()) {
                Map<String, Object> allocation = new HashMap<>();
                allocation.put("partyName", party.getName());
                allocation.put("seats", party.getSeats());
                finalAllocation.add(allocation);
            }
            response.put("finalAllocation", finalAllocation);
            
            return response;
            
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", "Failed to process district: " + e.getMessage());
            return errorResponse;
        }
    }
    
    public List<Map<String, Object>> getDistricts() {
        // This would typically fetch from a database
        // For now, return empty list
        return new ArrayList<>();
    }
    
    public Map<String, Object> saveDistrict(Map<String, Object> request) {
        // This would typically save to a database
        Map<String, Object> response = new HashMap<>();
        response.put("id", "1");
        response.put("message", "District saved successfully");
        return response;
    }
    
    public Map<String, Object> getDistrictResults(String id) {
        // This would typically fetch from a database
        Map<String, Object> response = new HashMap<>();
        response.put("error", "District not found");
        return response;
    }
    
    public Map<String, Object> updateDistrict(String id, Map<String, Object> request) {
        // This would typically update in a database
        Map<String, Object> response = new HashMap<>();
        response.put("message", "District updated successfully");
        return response;
    }
    
    public Map<String, Object> deleteDistrict(String id) {
        // This would typically delete from a database
        Map<String, Object> response = new HashMap<>();
        response.put("message", "District deleted successfully");
        return response;
    }
} 