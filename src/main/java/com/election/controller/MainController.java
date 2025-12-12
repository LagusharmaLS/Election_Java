package com.election.controller;

import com.election.model.District;
import com.election.model.Party;
import com.election.service.SeatAllocationService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Text;
import javafx.scene.layout.GridPane;
import javafx.beans.property.SimpleStringProperty;
import javafx.util.Callback;
import java.text.DecimalFormat;

public class MainController {
    
    @FXML private TextField districtNameField;
    @FXML private TextField totalSeatsField;
    @FXML private TextField partyNameField;
    @FXML private TextField voteCountField;
    @FXML private TableView<Party> partiesTable;
    @FXML private TableColumn<Party, String> partyNameColumn;
    @FXML private TableColumn<Party, Integer> voteCountColumn;
    @FXML private TableColumn<Party, String> votePercentageColumn;
    @FXML private TextArea resultsArea;
    @FXML private Text currentDistrictInfo;
    @FXML private Label partyCountLabel;
    @FXML private Label resultsStatusLabel;
    @FXML private Label statusLabel;
    
    private District currentDistrict;
    private ObservableList<Party> partiesList;
    private SeatAllocationService allocationService;
    private DecimalFormat decimalFormat;
    
    @FXML
    public void initialize() {
        partiesList = FXCollections.observableArrayList();
        allocationService = new SeatAllocationService();
        decimalFormat = new DecimalFormat("#.##");
        
        // Set up table columns
        partyNameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        voteCountColumn.setCellValueFactory(new PropertyValueFactory<>("voteCount"));
        votePercentageColumn.setCellValueFactory(cellData -> {
            Party party = cellData.getValue();
            if (currentDistrict != null && currentDistrict.getTotalValidVotes() > 0) {
                double percentage = (double) party.getVoteCount() / currentDistrict.getTotalValidVotes() * 100;
                return new SimpleStringProperty(decimalFormat.format(percentage) + "%");
            }
            return new SimpleStringProperty("0%");
        });
        
        partiesTable.setItems(partiesList);
        
        // Add context menu for table
        ContextMenu contextMenu = new ContextMenu();
        MenuItem deleteItem = new MenuItem("Delete Party");
        deleteItem.setOnAction(e -> handleDeleteParty());
        contextMenu.getItems().add(deleteItem);
        partiesTable.setContextMenu(contextMenu);
        
        // Add double-click to edit
        partiesTable.setRowFactory(tv -> {
            TableRow<Party> row = new TableRow<>();
            row.setOnMouseClicked(event -> {
                if (event.getClickCount() == 2 && !row.isEmpty()) {
                    handleEditParty(row.getItem());
                }
            });
            return row;
        });
        
        // Update UI
        updateUI();
    }
    
    @FXML
    private void handleAddDistrict() {
        try {
            String districtName = districtNameField.getText().trim();
            String seatsText = totalSeatsField.getText().trim();
            
            if (districtName.isEmpty() || seatsText.isEmpty()) {
                showAlert("Error", "Please enter both district name and total seats.", Alert.AlertType.ERROR);
                return;
            }
            
            int totalSeats = Integer.parseInt(seatsText);
            if (totalSeats <= 0) {
                showAlert("Error", "Total seats must be greater than 0.", Alert.AlertType.ERROR);
                return;
            }
            
            currentDistrict = new District(districtName, totalSeats);
            partiesList.clear();
            
            showAlert("Success", "District '" + districtName + "' created with " + totalSeats + " seats.", Alert.AlertType.INFORMATION);
            updateUI();
            
        } catch (NumberFormatException e) {
            showAlert("Error", "Please enter a valid number for total seats.", Alert.AlertType.ERROR);
        }
    }
    
    @FXML
    private void handleAddParty() {
        if (currentDistrict == null) {
            showAlert("Error", "Please create a district first.", Alert.AlertType.ERROR);
            return;
        }
        
        try {
            String partyName = partyNameField.getText().trim();
            String voteCountText = voteCountField.getText().trim();
            
            if (partyName.isEmpty() || voteCountText.isEmpty()) {
                showAlert("Error", "Please enter both party name and vote count.", Alert.AlertType.ERROR);
                return;
            }
            
            int voteCount = Integer.parseInt(voteCountText);
            if (voteCount < 0) {
                showAlert("Error", "Vote count cannot be negative.", Alert.AlertType.ERROR);
                return;
            }
            
            // Check for duplicate party names
            for (Party party : partiesList) {
                if (party.getName().equalsIgnoreCase(partyName)) {
                    showAlert("Error", "A party with this name already exists.", Alert.AlertType.ERROR);
                    return;
                }
            }
            
            Party party = new Party(partyName, voteCount);
            partiesList.add(party);
            currentDistrict.addParty(party);
            
            // Clear input fields
            partyNameField.clear();
            voteCountField.clear();
            
            updateUI();
            
        } catch (NumberFormatException e) {
            showAlert("Error", "Please enter a valid number for vote count.", Alert.AlertType.ERROR);
        }
    }
    
    @FXML
    private void handleDeleteParty() {
        Party selectedParty = partiesTable.getSelectionModel().getSelectedItem();
        if (selectedParty != null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirm Delete");
            alert.setHeaderText("Delete Party");
            alert.setContentText("Are you sure you want to delete '" + selectedParty.getName() + "'?");
            
            alert.showAndWait().ifPresent(response -> {
                if (response == ButtonType.OK) {
                    partiesList.remove(selectedParty);
                    currentDistrict.getParties().remove(selectedParty);
                    currentDistrict.setTotalValidVotes(currentDistrict.getTotalValidVotes() - selectedParty.getVoteCount());
                    updateUI();
                }
            });
        }
    }
    
    private void handleEditParty(Party party) {
        // Create a dialog for editing
        Dialog<Party> dialog = new Dialog<>();
        dialog.setTitle("Edit Party");
        dialog.setHeaderText("Edit party information");
        
        // Set the button types
        ButtonType saveButtonType = new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(saveButtonType, ButtonType.CANCEL);
        
        // Create the custom content
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new javafx.geometry.Insets(20, 150, 10, 10));
        
        TextField nameField = new TextField(party.getName());
        nameField.setPromptText("Party Name");
        TextField voteField = new TextField(String.valueOf(party.getVoteCount()));
        voteField.setPromptText("Vote Count");
        
        grid.add(new Label("Party Name:"), 0, 0);
        grid.add(nameField, 1, 0);
        grid.add(new Label("Vote Count:"), 0, 1);
        grid.add(voteField, 1, 1);
        
        dialog.getDialogPane().setContent(grid);
        
        // Request focus on the name field by default
        nameField.requestFocus();
        
        // Convert the result to a party when the save button is clicked
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == saveButtonType) {
                try {
                    String newName = nameField.getText().trim();
                    int newVoteCount = Integer.parseInt(voteField.getText().trim());
                    
                    if (newName.isEmpty() || newVoteCount < 0) {
                        showAlert("Error", "Please enter valid values.", Alert.AlertType.ERROR);
                        return null;
                    }
                    
                    party.setName(newName);
                    party.setVoteCount(newVoteCount);
                    
                    // Recalculate district totals
                    currentDistrict.setTotalValidVotes(0);
                    for (Party p : partiesList) {
                        currentDistrict.setTotalValidVotes(currentDistrict.getTotalValidVotes() + p.getVoteCount());
                    }
                    
                    updateUI();
                    return party;
                } catch (NumberFormatException e) {
                    showAlert("Error", "Please enter a valid number for vote count.", Alert.AlertType.ERROR);
                    return null;
                }
            }
            return null;
        });
        
        dialog.showAndWait();
    }
    
    @FXML
    private void handleCalculateAllocation() {
        if (currentDistrict == null) {
            showAlert("Error", "Please create a district first.", Alert.AlertType.ERROR);
            return;
        }
        
        if (partiesList.isEmpty()) {
            showAlert("Error", "Please add at least one party.", Alert.AlertType.ERROR);
            return;
        }
        
        try {
            statusLabel.setText("Calculating allocation...");
            resultsStatusLabel.setText("Processing...");
            
            // Process the district
            allocationService.processDistrict(currentDistrict);
            
            // Generate and display report
            String report = allocationService.generateReport(currentDistrict);
            resultsArea.setText(report);
            
            resultsStatusLabel.setText("Calculation complete");
            statusLabel.setText("Allocation calculated successfully");
            
            showAlert("Success", "Seat allocation calculation completed successfully!", Alert.AlertType.INFORMATION);
            
        } catch (Exception e) {
            showAlert("Error", "An error occurred during calculation: " + e.getMessage(), Alert.AlertType.ERROR);
            resultsStatusLabel.setText("Calculation failed");
            statusLabel.setText("Error during calculation");
            e.printStackTrace();
        }
    }
    
    @FXML
    private void handleClearAll() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirm Clear");
        alert.setHeaderText("Clear All Data");
        alert.setContentText("Are you sure you want to clear all district and party data?");
        
        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                currentDistrict = null;
                partiesList.clear();
                districtNameField.clear();
                totalSeatsField.clear();
                partyNameField.clear();
                voteCountField.clear();
                resultsArea.clear();
                updateUI();
                statusLabel.setText("All data cleared");
            }
        });
    }
    
    private void updateUI() {
        if (currentDistrict != null) {
            currentDistrictInfo.setText(String.format("%s (%d seats, %d total votes)", 
                currentDistrict.getName(), 
                currentDistrict.getTotalSeats(), 
                currentDistrict.getTotalValidVotes()));
        } else {
            currentDistrictInfo.setText("No district created");
        }
        
        partyCountLabel.setText(String.format("(%d parties)", partiesList.size()));
        
        // Refresh table to update percentages
        partiesTable.refresh();
    }
    
    private void showAlert(String title, String content, Alert.AlertType alertType) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
} 