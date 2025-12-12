package com.election;

import com.election.model.District;
import com.election.model.Party;
import com.election.service.SeatAllocationService;
import java.util.Scanner;
import java.util.List;

public class ElectionConsoleApp {
    
    private static Scanner scanner = new Scanner(System.in);
    private static SeatAllocationService allocationService = new SeatAllocationService();
    
    public static void main(String[] args) {
        System.out.println("=== ELECTION SEAT ALLOCATION SYSTEM ===");
        System.out.println();
        
        while (true) {
            try {
                // Get district information
                System.out.print("Enter district name: ");
                String districtName = scanner.nextLine().trim();
                
                if (districtName.isEmpty()) {
                    System.out.println("District name cannot be empty. Please try again.");
                    continue;
                }
                
                System.out.print("Enter total seats: ");
                int totalSeats = Integer.parseInt(scanner.nextLine().trim());
                
                if (totalSeats <= 0) {
                    System.out.println("Total seats must be greater than 0. Please try again.");
                    continue;
                }
                
                // Create district
                District district = new District(districtName, totalSeats);
                
                // Get party information
                System.out.println("\nEnter party information (enter empty party name to finish):");
                
                while (true) {
                    System.out.print("Party name: ");
                    String partyName = scanner.nextLine().trim();
                    
                    if (partyName.isEmpty()) {
                        break;
                    }
                    
                    System.out.print("Vote count: ");
                    int voteCount = Integer.parseInt(scanner.nextLine().trim());
                    
                    if (voteCount < 0) {
                        System.out.println("Vote count cannot be negative. Please try again.");
                        continue;
                    }
                    
                    Party party = new Party(partyName, voteCount);
                    district.addParty(party);
                    System.out.println("Party '" + partyName + "' added with " + voteCount + " votes.");
                }
                
                if (district.getParties().isEmpty()) {
                    System.out.println("No parties added. Please try again.");
                    continue;
                }
                
                // Process the district
                System.out.println("\nProcessing district...");
                allocationService.processDistrict(district);
                
                // Display results
                System.out.println("\n" + allocationService.generateReport(district));
                
                // Ask if user wants to continue
                System.out.print("\nDo you want to process another district? (y/n): ");
                String continueChoice = scanner.nextLine().trim().toLowerCase();
                
                if (!continueChoice.equals("y") && !continueChoice.equals("yes")) {
                    System.out.println("Thank you for using the Election Seat Allocation System!");
                    break;
                }
                
                System.out.println("\n" + "=".repeat(50) + "\n");
                
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format. Please enter a valid number.");
            } catch (Exception e) {
                System.out.println("An error occurred: " + e.getMessage());
                e.printStackTrace();
            }
        }
        
        scanner.close();
    }
} 